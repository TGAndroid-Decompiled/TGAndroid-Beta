package defpackage;
public final class pvd implements uaa {
    public final uaa a;
    public final long b;

    public pvd(uaa uaaVar, long j) {
        this.a = uaaVar;
        this.b = j;
    }

    @Override
    public final int a() {
        return this.a.a();
    }

    @Override
    public final void b() {
        this.a.b();
    }

    @Override
    public final boolean j() {
        return this.a.j();
    }

    @Override
    public final int n(long j) {
        return this.a.n(j - this.b);
    }

    @Override
    public final int u(ti4 ti4Var, te3 te3Var, int i) {
        int u = this.a.u(ti4Var, te3Var, i);
        if (u == -4) {
            te3Var.e += this.b;
        }
        return u;
    }
}
