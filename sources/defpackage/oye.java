package defpackage;
public final class oye implements ax9 {
    public final ax9 a;
    public final long b;

    public oye(ax9 ax9Var, long j) {
        this.a = ax9Var;
        this.b = j;
    }

    @Override
    public final int a() {
        return this.a.a();
    }

    @Override
    public final void c() {
        this.a.c();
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
    public final int p(oj3 oj3Var, ia3 ia3Var, int i) {
        int p = this.a.p(oj3Var, ia3Var, i);
        if (p == -4) {
            ia3Var.e += this.b;
        }
        return p;
    }
}
