package defpackage;
public final class pz0 extends ii9 {
    public final ii9 a;
    public final qz0 b;

    public pz0(qz0 qz0Var, ii9 ii9Var) {
        this.b = qz0Var;
        this.a = ii9Var;
    }

    @Override
    public final void a() {
        this.a.a();
    }

    @Override
    public final void b(int i, int i2) {
        this.a.b(i + (!((sz0) this.b.f).F1 ? 1 : 0), i2);
    }

    @Override
    public final void c(int i, int i2, Object obj) {
        this.a.c(i + (!((sz0) this.b.f).F1 ? 1 : 0), i2, obj);
    }

    @Override
    public final void d(int i, int i2) {
        this.a.d(i + (!((sz0) this.b.f).F1 ? 1 : 0), i2);
    }

    @Override
    public final void e(int i, int i2) {
        int i3 = !((sz0) this.b.f).F1 ? 1 : 0;
        this.a.e(i + i3, i2 + i3);
    }

    @Override
    public final void f(int i, int i2) {
        this.a.f(i + (!((sz0) this.b.f).F1 ? 1 : 0), i2);
    }
}
