package defpackage;
public final class bed implements Comparable {
    public final int a;
    public final xdd b;

    public bed(int i, xdd xddVar) {
        this.a = i;
        this.b = xddVar;
    }

    @Override
    public final int compareTo(Object obj) {
        return Integer.compare(this.a, ((bed) obj).a);
    }
}
