package Calculator;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;



public class CalDemo extends Frame {
    TextField display;
    Button btn0, btn1, btn2, btn3, btn4, btn5, btn6, btn7, btn8, btn9, btnAdd, btnSub, btnMul, btnDiv, btnEqual, btnCE;

    CalDemo() {
        display = new TextField("");
        display.setBounds(250, 250, 220, 40);
        Font f = new Font("Arial", Font.BOLD, 25);
        display.setFont(f);

        btn7 = new Button("7");
        btn7.setBounds(250, 300, 40, 35);
        btn7.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                display.setText(display.getText()+"7");
            }
        });

        btn8 = new Button("8");
        btn8.setBounds(310, 300, 40, 35);
        btn8.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                display.setText(display.getText()+"8");
            }
        });


        btn9 = new Button("9");
        btn9.setBounds(370, 300, 40, 35);
        btn9.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                display.setText(display.getText()+"9");
            }
        });

        btnDiv = new Button("÷");
        btnDiv.setBounds(430, 300, 40, 35);
        btnDiv.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                display.setText(display.getText()+"÷");
            }
        });

        btn4 = new Button("4");
        btn4.setBounds(250, 350, 40, 35);
        btn4.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                display.setText(display.getText()+"4");
            }
        });

        btn5= new Button("5");
        btn5.setBounds(310, 350, 40, 35);
        btn5.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                display.setText(display.getText()+"5");
            }
        });

        btn6 = new Button("6");
        btn6.setBounds(370, 350, 40, 35);
        btn6.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                display.setText(display.getText()+"6");
            }
        });

        btnMul = new Button("x");
        btnMul.setBounds(430, 350, 40, 35);
        btnMul.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                display.setText(display.getText()+"x");
            }
        });

        btn1 = new Button("1");
        btn1.setBounds(250, 400, 40, 35);
        btn1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                display.setText(display.getText()+"1");
            }
        });

        btn2 = new Button("2");
        btn2.setBounds(310, 400, 40, 35);
        btn2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                display.setText(display.getText()+"2");
            }
        });

        btn3 = new Button("3");
        btn3.setBounds(370, 400, 40, 35);
        btn3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                display.setText(display.getText()+"3");
            }
        });

        btnSub = new Button("-");
        btnSub.setBounds(430, 400, 40, 35);
        btnSub.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                display.setText(display.getText()+"-");
            }
        });

        btn0 = new Button("0");
        btn0.setBounds(250, 450, 40, 35);
        btn0.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                display.setText(display.getText()+"0");
            }
        });

        btnEqual = new Button("=");
        btnEqual.setBounds(310, 450, 40, 35);
        btnEqual.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String text = display.getText();
                int result = 0;

                try {
                    if (text.contains("+")) {
                        String[] parts = text.split("\\+");

                        for (String num : parts) {
                            result += Integer.parseInt(num);
                        }
                    }
                    else if (text.contains("-")) {
                        String[] parts = text.split("-");

                        result = Integer.parseInt(parts[0]);
                        for (int i = 1; i < parts.length; i++) {
                            result -= Integer.parseInt(parts[i]);
                        }
                    }
                    else if (text.contains("x")) {
                        String[] parts = text.split("x");

                        result = 1;
                        for (String num : parts) {
                            result *= Integer.parseInt(num);
                        }
                    }
                    else if (text.contains("÷")) {
                        String[] parts = text.split("÷");

                        result = Integer.parseInt(parts[0]);
                        for (int i = 1; i < parts.length; i++) {
                            result /= Integer.parseInt(parts[i]);
                        }
                    }

                    display.setText(String.valueOf(result));

                } catch (Exception ex) {
                    display.setText("Error");
                }
            }
        });

        btnAdd = new Button("+");
        btnAdd.setBounds(370, 450, 40, 35);
        btnAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                display.setText(display.getText()+"+");
            }
        });

        btnCE = new Button("CE");
        btnCE.setBounds(430, 450, 40, 35);
        btnCE.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                display.setText("");
            }
        });




        add(display);
        add(btn9);
        add(btn8);
        add(btn7);
        add(btnDiv);
        add(btn4);
        add(btn5);
        add(btn6);
        add(btnMul);
        add(btn1);
        add(btn2);
        add(btn3);
        add(btnSub);
        add(btn0);
        add(btnEqual);
        add(btnAdd);
        add(btnCE);

        setLayout(null);
        setSize(500, 500);
        setTitle("Calculator");
        setVisible(true);
    }

    public static void main(String[] args) {
        new CalDemo();
    }

}
