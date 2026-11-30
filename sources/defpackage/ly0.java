package defpackage;
public final class ly0 extends t99 {
    public final t99 a;
    public final my0 b;

    public ly0(my0 my0Var, t99 t99Var) {
        this.b = my0Var;
        this.a = t99Var;
    }

    @Override
    public final void a() {
        this.a.a();
    }

    @Override
    public final void b(int i, int i2) {
        this.a.b(i + (!((oy0) this.b.f).J1 ? 1 : 0), i2);
    }

    @Override
    public final void c(int i, int i2, Object obj) {
        this.a.c(i + (!((oy0) this.b.f).J1 ? 1 : 0), i2, obj);
    }

    @Override
    public final void d(int i, int i2) {
        this.a.d(i + (!((oy0) this.b.f).J1 ? 1 : 0), i2);
    }

    @Override
    public final void e(int i, int i2) {
        int i3 = !((oy0) this.b.f).J1 ? 1 : 0;
        this.a.e(i + i3, i2 + i3);
    }

    @Override
    public final void f(int i, int i2) {
        this.a.f(i + (!((oy0) this.b.f).J1 ? 1 : 0), i2);
    }
}
