package defpackage;
public final class nvb implements rw9 {
    public final rw9 a;
    public final long b;

    public nvb(rw9 rw9Var, long j) {
        this.a = rw9Var;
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
    public final int h(ao4 ao4Var, ea3 ea3Var, int i) {
        int h = this.a.h(ao4Var, ea3Var, i);
        if (h == -4) {
            ea3Var.e += this.b;
        }
        return h;
    }

    @Override
    public final boolean j() {
        return this.a.j();
    }

    @Override
    public final int n(long j) {
        return this.a.n(j - this.b);
    }
}
