import javax.swing.*;
import java.awt.event.*;
 class cal implements ActionListener
 {
	JFrame jf;
	JLabel l1,l2,l3;
	JTextField t1,t2,t3;
	JButton b1,b2,b3,b4,b5;
	cal(){
		jf=new JFrame("ADVANCED CALCULATOR");
        l1=new JLabel("enter first no:");
        l1.setBounds(50,50,150,50);
        jf.add(l1);
        t1=new JTextField();
        t1.setBounds(220,50,150,50);
        jf.add(t1);
        l2=new JLabel("enter second no:");
        l2.setBounds(50,120,150,50);
        jf.add(l2);
        t2=new JTextField();
        t2.setBounds(220,120,150,50);
        jf.add(t2);
        l3=new JLabel("result");
        l3.setBounds(50,190,150,50);
        jf.add(l3);
        t3=new JTextField();
        t3.setBounds(220,190,220,50);
        jf.add(t3);
        b1=new JButton("ADD");
        b1.setBounds(30,260,150,50);
        jf.add(b1);
        b2=new JButton("SUB");
        b2.setBounds(200,260,150,50);
        jf.add(b2);
         b3=new JButton("MUL");
        b3.setBounds(370,260,150,50);
        jf.add(b3);
         b4=new JButton("DIV");
        b4.setBounds(60,330,150,50);
        jf.add(b4);
         b5=new JButton("CLEAR");
        b5.setBounds(230,330,150,50);
        jf.add(b5);
        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);
        b5.addActionListener(this);
        jf.setSize(600,600);
        jf.setLayout(null);
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jf.setVisible(true);
    }
        void calculate(String s1,String s2,String op)
    {
        if(s1.matches("-?\\d+")&&s2.matches("-?\\d+"))
        {
        int x=Integer.parseInt(s1);
        int y=Integer.parseInt(s2);
        int z=0;
             if(op.equals("ADD"))
             {
             z=x+y;
             }
             if(op.equals("SUB"))
             {
                z=x-y;
             }
              if(op.equals("MUL"))
             {
             z=x*y;
             }
              if(op.equals("DIV"))
             {
                if(y==0)
                {
                 t3.setText("DIVISION BY ZERO NOT POSSIBLE!");
                 return;  
                }
             z=x/y;
             }
             t3.setText(String.valueOf(z));
         }
       else if(s1.matches("-?\\d+(\\.\\d+)?")&&s2.matches("-?\\d+(\\.\\d+)?")&&((s1.contains("."))||s2.contains(".")))
        {
         double x=Double.parseDouble(s1);
         double y=Double.parseDouble(s2);
         double z=0;
           if(op.equals("ADD"))
             {
             z=x+y;
             t3.setText(String.valueOf(z));
             }
             if(op.equals("SUB"))
             {
                z=x-y;
                t3.setText(String.valueOf(z));
             }
              if(op.equals("MUL"))
             {
             z=x*y;
              t3.setText(String.format("%.2f",z));
             }
              if(op.equals("DIV"))
             {
             if(y==0)
              {
                 t3.setText("DIVISION BY ZERO NOT POSSIBLE!");
                 return;  
              }
               z=x/y;
               t3.setText(String.valueOf(z));
            }
         }
         else{
              if(op.equals("ADD"))
             {
            t3.setText(String.valueOf(s1+s2));
             }
             if(op.equals("SUB"))
             {
                t3.setText(String.valueOf(s1.compareTo(s2)));
             }
              if(op.equals("MUL"))
             {
               if(s1.length()==s2.length())
               {
                String r="";
                for(int i=0;i<s1.length();i++)
                {
                 int x=s1.charAt(i);
                 int y=s2.charAt(i);
                 r+=(x*y)+" ";
                }
                t3.setText(r);
               }
               else
               {
                 t3.setText("STRINGS LENGTH MUST BE EQUAL!");
               }
             }
              if(op.equals("DIV"))
             {
            if(s1.length()==s2.length())
               {
                String r="";
                for(int i=0;i<s1.length();i++)
                {
                 int x=s1.charAt(i);
                 int y=s2.charAt(i);
                  if(y==0)
                 {
                 t3.setText("DIVISION BY ZERO NOT POSSIBLE!");
                 return;  
                 }
                 r+=(x/y)+" ";
                }
                t3.setText(r);
               }
               else
               {
                 t3.setText("STRINGS LENGTH MUST BE EQUAL!");
               };
             }
            } 
      }
	public void actionPerformed(ActionEvent ae){
        String s1=t1.getText().trim();
        String s2=t2.getText().trim();
	if(ae.getSource()==b1)
    {
		calculate(s1,s2,"ADD");
	}
    if(ae.getSource()==b2)
    {
        calculate(s1,s2,"SUB");
    }
    if(ae.getSource()==b3)
    {
        calculate(s1,s2,"MUL");
    }
    if(ae.getSource()==b4)
    {
        calculate(s1,s2,"DIV");
    }
		if(ae.getSource()==b5){
			t1.setText("");
			t2.setText("");
			t3.setText("");
		}
	}
}
public class f1swing{
	public static void main(String[]args){
		new cal();
	}
}
