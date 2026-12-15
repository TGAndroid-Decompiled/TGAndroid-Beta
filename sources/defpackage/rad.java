package defpackage;
public final class rad implements Comparable {
    public final int a;
    public final nad b;

    public rad(int i, nad nadVar) {
        this.a = i;
        this.b = nadVar;
    }

    @Override
    public final int compareTo(Object obj) {
        return Integer.compare(this.a, ((rad) obj).a);
    }
}
