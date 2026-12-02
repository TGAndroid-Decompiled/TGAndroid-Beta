package defpackage;
public final class nxb implements ky9 {
    public final ky9 a;
    public final long b;

    public nxb(ky9 ky9Var, long j) {
        this.a = ky9Var;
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
    public final int p(em4 em4Var, rb3 rb3Var, int i) {
        int p = this.a.p(em4Var, rb3Var, i);
        if (p == -4) {
            rb3Var.e += this.b;
        }
        return p;
    }
}
