package defpackage;
public final class kz0 extends ca9 {
    public final ca9 a;
    public final lz0 b;

    public kz0(lz0 lz0Var, ca9 ca9Var) {
        this.b = lz0Var;
        this.a = ca9Var;
    }

    @Override
    public final void a() {
        this.a.a();
    }

    @Override
    public final void b(int i, int i2) {
        this.a.b(i + (!((nz0) this.b.f).J1 ? 1 : 0), i2);
    }

    @Override
    public final void c(int i, int i2, Object obj) {
        this.a.c(i + (!((nz0) this.b.f).J1 ? 1 : 0), i2, obj);
    }

    @Override
    public final void d(int i, int i2) {
        this.a.d(i + (!((nz0) this.b.f).J1 ? 1 : 0), i2);
    }

    @Override
    public final void e(int i, int i2) {
        int i3 = !((nz0) this.b.f).J1 ? 1 : 0;
        this.a.e(i + i3, i2 + i3);
    }

    @Override
    public final void f(int i, int i2) {
        this.a.f(i + (!((nz0) this.b.f).J1 ? 1 : 0), i2);
    }
}
