package br.com.coder.cm.visao;

import br.com.coder.cm.modelo.Campo;

import java.util.HashMap;
import java.util.Map;

import br.com.coder.cm.modelo.Tabuleiro;

import javax.swing.*;
import java.awt.*;

@SuppressWarnings("serial")
public class PainelTabuleiro extends JPanel {

    private final Map<Campo, CampoBotao> botoes = new HashMap<>();

    public PainelTabuleiro(Tabuleiro tabuleiro, JLabel contador) {
        setLayout(new GridLayout(tabuleiro.getLinhas(), tabuleiro.getColunas()));

        tabuleiro.paraCada(c -> {
            CampoBotao botao = new CampoBotao(c, tabuleiro, this);
            botoes.put(c, botao);
            add(botao);
        });

        tabuleiro.registrarObservador(resultado -> {
            SwingUtilities.invokeLater(() -> {
                if (tabuleiro.objetiboAlcancado()) {
                    JOptionPane.showMessageDialog(this, "Ganhou !!");
                } else {
                    JOptionPane.showMessageDialog(this, "PERDEU");
                }

                tabuleiro.reiniciar();
                contador.setText("Movimentos: 0");
            });
        });

        tabuleiro.registrarObservadorMovimento(movimentos -> {
            SwingUtilities.invokeLater(() -> {
                contador.setText("Movimentos: " + movimentos);
            });
        });
    }

    public void destacarVizinhos(Campo campo) {
        campo.getVizinhos().forEach(vizinho -> {
            CampoBotao botao = botoes.get(vizinho);

            if (botao != null) {
                botao.destacar();
            }
        });
    }

    public void removerDestaque(Campo campo) {
        campo.getVizinhos().forEach(vizinho -> {
            CampoBotao botao = botoes.get(vizinho);

            if (botao != null) {
                botao.restaurarCor();
            }
        });
    }
}
