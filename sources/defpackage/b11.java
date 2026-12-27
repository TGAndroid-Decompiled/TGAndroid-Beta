package defpackage;
public final class b11 extends vo9 {
    public final vo9 a;
    public final c11 b;

    public b11(c11 c11Var, vo9 vo9Var) {
        this.b = c11Var;
        this.a = vo9Var;
    }

    @Override
    public final void a() {
        this.a.a();
    }

    @Override
    public final void b(int i, int i2) {
        this.a.b(i + (!((e11) this.b.f).I1 ? 1 : 0), i2);
    }

    @Override
    public final void c(int i, int i2, Object obj) {
        this.a.c(i + (!((e11) this.b.f).I1 ? 1 : 0), i2, obj);
    }

    @Override
    public final void d(int i, int i2) {
        this.a.d(i + (!((e11) this.b.f).I1 ? 1 : 0), i2);
    }

    @Override
    public final void e(int i, int i2) {
        int i3 = !((e11) this.b.f).I1 ? 1 : 0;
        this.a.e(i + i3, i2 + i3);
    }

    @Override
    public final void f(int i, int i2) {
        this.a.f(i + (!((e11) this.b.f).I1 ? 1 : 0), i2);
    }
}
