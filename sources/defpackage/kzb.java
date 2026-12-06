package defpackage;
public final class kzb implements c0a {
    public final c0a a;
    public final long b;

    public kzb(c0a c0aVar, long j) {
        this.a = c0aVar;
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
    public final boolean i() {
        return this.a.i();
    }

    @Override
    public final int m(long j) {
        return this.a.m(j - this.b);
    }

    @Override
    public final int q(xp4 xp4Var, wb3 wb3Var, int i) {
        int q = this.a.q(xp4Var, wb3Var, i);
        if (q == -4) {
            wb3Var.e += this.b;
        }
        return q;
    }
}
