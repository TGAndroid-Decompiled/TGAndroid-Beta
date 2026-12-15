package defpackage;
public final class q1c implements u1a {
    public final u1a a;
    public final long b;

    public q1c(u1a u1aVar, long j) {
        this.a = u1aVar;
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
    public final int t(oq4 oq4Var, nc3 nc3Var, int i) {
        int t = this.a.t(oq4Var, nc3Var, i);
        if (t == -4) {
            nc3Var.e += this.b;
        }
        return t;
    }
}
