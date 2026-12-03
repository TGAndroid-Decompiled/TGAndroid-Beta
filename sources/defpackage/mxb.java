package defpackage;
public final class mxb implements jy9 {
    public final jy9 a;
    public final long b;

    public mxb(jy9 jy9Var, long j) {
        this.a = jy9Var;
        this.b = j;
    }

    @Override
    public final int a() {
        return this.a.a();
    }

    @Override
    public final void g() {
        this.a.g();
    }

    @Override
    public final boolean i() {
        return this.a.i();
    }

    @Override
    public final int m(long j) {
        return this.a.m(j - this.b);
    }

    @Override
    public final int p(dm4 dm4Var, rb3 rb3Var, int i) {
        int p = this.a.p(dm4Var, rb3Var, i);
        if (p == -4) {
            rb3Var.e += this.b;
        }
        return p;
    }
}
