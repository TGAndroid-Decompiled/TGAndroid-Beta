package defpackage;
public final class c1g implements Comparable {
    public final int a;
    public final y0g b;

    public c1g(int i, y0g y0gVar) {
        this.a = i;
        this.b = y0gVar;
    }

    @Override
    public final int compareTo(Object obj) {
        return Integer.compare(this.a, ((c1g) obj).a);
    }
}
