package defpackage;
public final class lcc implements cba {
    public final cba a;
    public final long b;

    public lcc(cba cbaVar, long j) {
        this.a = cbaVar;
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
    public final int r(aj4 aj4Var, bf3 bf3Var, int i) {
        int r = this.a.r(aj4Var, bf3Var, i);
        if (r == -4) {
            bf3Var.e += this.b;
        }
        return r;
    }
}
