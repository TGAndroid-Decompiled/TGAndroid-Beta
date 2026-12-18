package defpackage;
public final class cld implements Comparable {
    public final int a;
    public final ykd b;

    public cld(int i, ykd ykdVar) {
        this.a = i;
        this.b = ykdVar;
    }

    @Override
    public final int compareTo(Object obj) {
        return Integer.compare(this.a, ((cld) obj).a);
    }
}
