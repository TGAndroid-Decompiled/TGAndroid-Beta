package defpackage;
public final class jmd implements Comparable {
    public final int a;
    public final fmd b;

    public jmd(int i, fmd fmdVar) {
        this.a = i;
        this.b = fmdVar;
    }

    @Override
    public final int compareTo(Object obj) {
        return Integer.compare(this.a, ((jmd) obj).a);
    }
}
