package defpackage;
public final class abc implements caa {
    public final caa a;
    public final long b;

    public abc(caa caaVar, long j) {
        this.a = caaVar;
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
    public final boolean j() {
        return this.a.j();
    }

    @Override
    public final int o(long j) {
        return this.a.o(j - this.b);
    }

    @Override
    public final int r(yi4 yi4Var, ze3 ze3Var, int i) {
        int r = this.a.r(yi4Var, ze3Var, i);
        if (r == -4) {
            ze3Var.e += this.b;
        }
        return r;
    }
}
