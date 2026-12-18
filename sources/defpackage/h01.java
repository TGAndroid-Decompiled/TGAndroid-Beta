package defpackage;
public final class h01 extends in9 {
    public final in9 a;
    public final i01 b;

    public h01(i01 i01Var, in9 in9Var) {
        this.b = i01Var;
        this.a = in9Var;
    }

    @Override
    public final void a() {
        this.a.a();
    }

    @Override
    public final void b(int i, int i2) {
        this.a.b(i + (!((k01) this.b.f).I1 ? 1 : 0), i2);
    }

    @Override
    public final void c(int i, int i2, Object obj) {
        this.a.c(i + (!((k01) this.b.f).I1 ? 1 : 0), i2, obj);
    }

    @Override
    public final void d(int i, int i2) {
        this.a.d(i + (!((k01) this.b.f).I1 ? 1 : 0), i2);
    }

    @Override
    public final void e(int i, int i2) {
        int i3 = !((k01) this.b.f).I1 ? 1 : 0;
        this.a.e(i + i3, i2 + i3);
    }

    @Override
    public final void f(int i, int i2) {
        this.a.f(i + (!((k01) this.b.f).I1 ? 1 : 0), i2);
    }
}
