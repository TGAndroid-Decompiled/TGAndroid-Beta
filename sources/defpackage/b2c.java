package defpackage;
public final class b2c implements a2a {
    public final a2a a;
    public final long b;

    public b2c(a2a a2aVar, long j) {
        this.a = a2aVar;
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
    public final int o(long j) {
        return this.a.o(j - this.b);
    }

    @Override
    public final int t(rq4 rq4Var, nc3 nc3Var, int i) {
        int t = this.a.t(rq4Var, nc3Var, i);
        if (t == -4) {
            nc3Var.e += this.b;
        }
        return t;
    }
}
