package defpackage;
public final class dzb implements rz9 {
    public final rz9 a;
    public final long b;

    public dzb(rz9 rz9Var, long j) {
        this.a = rz9Var;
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
    public final boolean i() {
        return this.a.i();
    }

    @Override
    public final int m(long j) {
        return this.a.m(j - this.b);
    }

    @Override
    public final int p(nm4 nm4Var, rb3 rb3Var, int i) {
        int p = this.a.p(nm4Var, rb3Var, i);
        if (p == -4) {
            rb3Var.e += this.b;
        }
        return p;
    }
}
