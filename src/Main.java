import java.util.function.BiFunction;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        BiFunction<Integer,Integer,Integer > Addition=(a,b)->a+b;
        BiFunction<Integer,Integer,Integer > Subtraction=(a,b)->a-b;
        BiFunction<Integer,Integer,Integer > Multiplication=(a,b)->a*b;
        BiFunction<Integer,Integer,Integer > Division=(a,b)->a/b;
        int num1=10;
        int num2=5;
        System.out.println("Addition is:"+num1+ "+" +num2+ "="+FunctionalCalculator.calculate(num1,num2,Addition));
        System.out.println("Subtraction is:"+num1+ "-" +num2+ "=" +FunctionalCalculator.calculate(num1,num2,Subtraction));
        System.out.println("Multiplication is:"+num1+ "*" +num2+ "="+FunctionalCalculator.calculate(num1,num2,Multiplication));
        System.out.println("Addition is:"+num1+ "/" +num2+ "="+FunctionalCalculator.calculate(num1,num2,Division));


    }
}