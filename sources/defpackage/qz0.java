package defpackage;
public final class qz0 extends xb9 {
    public final xb9 a;
    public final rq0 b;

    public qz0(rq0 rq0Var, xb9 xb9Var) {
        this.b = rq0Var;
        this.a = xb9Var;
    }

    @Override
    public final void a() {
        this.a.a();
    }

    @Override
    public final void b(int i, int i2) {
        this.a.b(i + (!((sz0) this.b.f).I1 ? 1 : 0), i2);
    }

    @Override
    public final void c(int i, int i2, Object obj) {
        this.a.c(i + (!((sz0) this.b.f).I1 ? 1 : 0), i2, obj);
    }

    @Override
    public final void d(int i, int i2) {
        this.a.d(i + (!((sz0) this.b.f).I1 ? 1 : 0), i2);
    }

    @Override
    public final void e(int i, int i2) {
        int i3 = !((sz0) this.b.f).I1 ? 1 : 0;
        this.a.e(i + i3, i2 + i3);
    }

    @Override
    public final void f(int i, int i2) {
        this.a.f(i + (!((sz0) this.b.f).I1 ? 1 : 0), i2);
    }
}
