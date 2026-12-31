package defpackage;
public final class u8g implements Comparable {
    public final int a;
    public final q8g b;

    public u8g(int i, q8g q8gVar) {
        this.a = i;
        this.b = q8gVar;
    }

    @Override
    public final int compareTo(Object obj) {
        return Integer.compare(this.a, ((u8g) obj).a);
    }
}
