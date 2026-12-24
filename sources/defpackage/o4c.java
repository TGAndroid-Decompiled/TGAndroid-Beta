package defpackage;
public final class o4c implements t3a {
    public final t3a a;
    public final long b;

    public o4c(t3a t3aVar, long j) {
        this.a = t3aVar;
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
    public final int o(long j) {
        return this.a.o(j - this.b);
    }

    @Override
    public final int r(fn4 fn4Var, ic3 ic3Var, int i) {
        int r = this.a.r(fn4Var, ic3Var, i);
        if (r == -4) {
            ic3Var.e += this.b;
        }
        return r;
    }
}
