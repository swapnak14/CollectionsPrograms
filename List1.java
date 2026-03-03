import java.util.ArrayList;
public class List1
{
    public static void main(String[] args) {
    ArrayList<Integer> al = new ArrayList<>();
        al.add(20);
        al.add(30);
        al.add(40);
        al.add(30);
        al.add(50);
        al.add(50);
       al.remove(2);
       al.remove(Integer.valueOf(30));
       al.removeIf(n->n==50);
       ArrayList<Integer> al2 = new ArrayList<>(al);
System.out.println(al2);
}
}