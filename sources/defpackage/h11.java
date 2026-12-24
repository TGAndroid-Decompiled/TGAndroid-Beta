package defpackage;
public final class h11 extends bp9 {
    public final bp9 a;
    public final i11 b;

    public h11(i11 i11Var, bp9 bp9Var) {
        this.b = i11Var;
        this.a = bp9Var;
    }

    @Override
    public final void a() {
        this.a.a();
    }

    @Override
    public final void b(int i, int i2) {
        this.a.b(i + (!((k11) this.b.f).I1 ? 1 : 0), i2);
    }

    @Override
    public final void c(int i, int i2, Object obj) {
        this.a.c(i + (!((k11) this.b.f).I1 ? 1 : 0), i2, obj);
    }

    @Override
    public final void d(int i, int i2) {
        this.a.d(i + (!((k11) this.b.f).I1 ? 1 : 0), i2);
    }

    @Override
    public final void e(int i, int i2) {
        int i3 = !((k11) this.b.f).I1 ? 1 : 0;
        this.a.e(i + i3, i2 + i3);
    }

    @Override
    public final void f(int i, int i2) {
        this.a.f(i + (!((k11) this.b.f).I1 ? 1 : 0), i2);
    }
}
