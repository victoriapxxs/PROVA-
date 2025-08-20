double nota2 = 6;
        double nota3 = 9;
        double nota4 = 10;
        double nota5 = 7;
        double nota6 = 6;import java.util.*;

public class Main {
    public static void main(String[] args) {
        
        
        double nota1 = 7;
        
        double nota7 = 9;
        double nota8 = 10;
       
        double bimestre1 = (nota1 + nota2) / 2;
        double bimestre2 = (nota3 + nota4) / 2;
        double bimestre3 = (nota5 + nota6) / 2;
        double bimestre4 = (nota7 + nota8) / 2;
        
        double semestral1 = (bimestre1 + bimestre2) / 2;
        double semestral2 = (bimestre3 + bimestre4) / 2;
        double mediaFinal = (semestral1 + semestral2) /2;
        
        System.out.println("A nota do primeiro bimestre é: " + bimestre1);
        System.out.println("A nota do segundo bimestre é: " + bimestre2);
        System.out.println("A nota primeira nota semestral é: " + semestral1 );
        System.out.println("A nota segunda nota semestral é: " + semestral2 );
        System.out.println("A nota final é: " + mediaFinal);
    }
}