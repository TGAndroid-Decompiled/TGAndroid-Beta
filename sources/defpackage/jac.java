package defpackage;
public final class jac implements o9a {
    public final o9a a;
    public final long b;

    public jac(o9a o9aVar, long j) {
        this.a = o9aVar;
        this.b = j;
    }

    @Override
    public final int a() {
        return this.a.a();
    }

    @Override
    public final int b(bb4 bb4Var, xd3 xd3Var, int i) {
        int b = this.a.b(bb4Var, xd3Var, i);
        if (b == -4) {
            xd3Var.e += this.b;
        }
        return b;
    }

    @Override
    public final void g() {
        this.a.g();
    }

    @Override
    public final boolean k() {
        return this.a.k();
    }

    @Override
    public final int p(long j) {
        return this.a.p(j - this.b);
    }
}
