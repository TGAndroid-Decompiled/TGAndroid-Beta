package defpackage;
public final class gub implements jv9 {
    public final jv9 a;
    public final long b;

    public gub(jv9 jv9Var, long j) {
        this.a = jv9Var;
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
    public final int i(vn4 vn4Var, ba3 ba3Var, int i) {
        int i2 = this.a.i(vn4Var, ba3Var, i);
        if (i2 == -4) {
            ba3Var.e += this.b;
        }
        return i2;
    }

    @Override
    public final boolean k() {
        return this.a.k();
    }

    @Override
    public final int o(long j) {
        return this.a.o(j - this.b);
    }
}
