package defpackage;
public final class mxb implements ky9 {
    public final ky9 a;
    public final long b;

    public mxb(ky9 ky9Var, long j) {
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
    public final int p(em4 em4Var, sb3 sb3Var, int i) {
        int p = this.a.p(em4Var, sb3Var, i);
        if (p == -4) {
            sb3Var.e += this.b;
        }
        return p;
    }
}
