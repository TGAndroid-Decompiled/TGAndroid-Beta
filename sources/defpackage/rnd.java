package defpackage;
public final class rnd implements Comparable {
    public final int a;
    public final nnd b;

    public rnd(int i, nnd nndVar) {
        this.a = i;
        this.b = nndVar;
    }

    @Override
    public final int compareTo(Object obj) {
        return Integer.compare(this.a, ((rnd) obj).a);
    }
}
