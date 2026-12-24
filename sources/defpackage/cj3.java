package defpackage;
public final class cj3 extends ij3 implements Comparable {
    public final int e;
    public final int f;

    public cj3(int i, rmc rmcVar, int i2, fj3 fj3Var, int i3) {
        super(i, rmcVar, i2);
        this.e = dg9.c(i3, fj3Var.B0) ? 1 : 0;
        this.f = this.d.b();
    }

    @Override
    public final int a() {
        return this.e;
    }

    @Override
    public final int compareTo(Object obj) {
        return Integer.compare(this.f, ((cj3) obj).f);
    }
}
