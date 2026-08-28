public class Optional {
    public static void main(String[] args) {
        System.out.println("minutes" +1678/60+ "seconds" + 1678%60);
        double m = 2;
        double b = 4;
        System.out.println("Y intercept:" + b);
        System.out.println("X intercept:" + -b/m); 
        double a = 1;
        double B = 3;
        double c = 1;
        double zero = (-b + Math.sqrt(b*b - 4*a*c ))/2*a;
        double zero2 = (-b - Math.sqrt(b*b - 4*a*c ))/2*a;
        System.out.println(zero + " " + zero2);



    
    }
    
}
