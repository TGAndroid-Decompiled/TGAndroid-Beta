package defpackage;
public final class sub implements tv9 {
    public final tv9 a;
    public final long b;

    public sub(tv9 tv9Var, long j) {
        this.a = tv9Var;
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
    public final int p(pk4 pk4Var, ab3 ab3Var, int i) {
        int p = this.a.p(pk4Var, ab3Var, i);
        if (p == -4) {
            ab3Var.e += this.b;
        }
        return p;
    }
}
