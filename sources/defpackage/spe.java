package defpackage;
public final class spe implements y2a {
    public final y2a a;
    public final long b;

    public spe(y2a y2aVar, long j) {
        this.a = y2aVar;
        this.b = j;
    }

    @Override
    public final int a() {
        return this.a.a();
    }

    @Override
    public final boolean d() {
        return this.a.d();
    }

    @Override
    public final void e() {
        this.a.e();
    }

    @Override
    public final int o(long j) {
        return this.a.o(j - this.b);
    }

    @Override
    public final int p(ey3 ey3Var, xb3 xb3Var, int i) {
        int p = this.a.p(ey3Var, xb3Var, i);
        if (p == -4) {
            xb3Var.e += this.b;
        }
        return p;
    }
}
