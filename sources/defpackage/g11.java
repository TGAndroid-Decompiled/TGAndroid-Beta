package defpackage;
public final class g11 extends bo9 {
    public final bo9 a;
    public final h11 b;

    public g11(h11 h11Var, bo9 bo9Var) {
        this.b = h11Var;
        this.a = bo9Var;
    }

    @Override
    public final void a() {
        this.a.a();
    }

    @Override
    public final void b(int i, int i2) {
        this.a.b(i + (!((j11) this.b.f).I1 ? 1 : 0), i2);
    }

    @Override
    public final void c(int i, int i2, Object obj) {
        this.a.c(i + (!((j11) this.b.f).I1 ? 1 : 0), i2, obj);
    }

    @Override
    public final void d(int i, int i2) {
        this.a.d(i + (!((j11) this.b.f).I1 ? 1 : 0), i2);
    }

    @Override
    public final void e(int i, int i2) {
        int i3 = !((j11) this.b.f).I1 ? 1 : 0;
        this.a.e(i + i3, i2 + i3);
    }

    @Override
    public final void f(int i, int i2) {
        this.a.f(i + (!((j11) this.b.f).I1 ? 1 : 0), i2);
    }
}
