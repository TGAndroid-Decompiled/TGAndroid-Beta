package defpackage;
public final class iz0 extends tc9 {
    public final tc9 a;
    public final jz0 b;

    public iz0(jz0 jz0Var, tc9 tc9Var) {
        this.b = jz0Var;
        this.a = tc9Var;
    }

    @Override
    public final void a() {
        this.a.a();
    }

    @Override
    public final void b(int i, int i2) {
        this.a.b(i + (!((lz0) this.b.f).F1 ? 1 : 0), i2);
    }

    @Override
    public final void c(int i, int i2, Object obj) {
        this.a.c(i + (!((lz0) this.b.f).F1 ? 1 : 0), i2, obj);
    }

    @Override
    public final void d(int i, int i2) {
        this.a.d(i + (!((lz0) this.b.f).F1 ? 1 : 0), i2);
    }

    @Override
    public final void e(int i, int i2) {
        int i3 = !((lz0) this.b.f).F1 ? 1 : 0;
        this.a.e(i + i3, i2 + i3);
    }

    @Override
    public final void f(int i, int i2) {
        this.a.f(i + (!((lz0) this.b.f).F1 ? 1 : 0), i2);
    }
}
