package defpackage;
public final class swb implements tx9 {
    public final tx9 a;
    public final long b;

    public swb(tx9 tx9Var, long j) {
        this.a = tx9Var;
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
    public final int p(jl4 jl4Var, ya3 ya3Var, int i) {
        int p = this.a.p(jl4Var, ya3Var, i);
        if (p == -4) {
            ya3Var.e += this.b;
        }
        return p;
    }
}
