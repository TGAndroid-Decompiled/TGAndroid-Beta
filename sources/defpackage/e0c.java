package defpackage;
public final class e0c implements x0a {
    public final x0a a;
    public final long b;

    public e0c(x0a x0aVar, long j) {
        this.a = x0aVar;
        this.b = j;
    }

    @Override
    public final int a() {
        return this.a.a();
    }

    @Override
    public final void f() {
        this.a.f();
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
    public final int o(dq4 dq4Var, bc3 bc3Var, int i) {
        int o = this.a.o(dq4Var, bc3Var, i);
        if (o == -4) {
            bc3Var.e += this.b;
        }
        return o;
    }
}
