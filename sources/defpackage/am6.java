package defpackage;
public final class am6 implements f76 {
    public final g76 a;
    public final bm6 b;

    public am6(bm6 bm6Var, g76 g76Var) {
        this.b = bm6Var;
        this.a = g76Var;
    }

    @Override
    public final void e() {
        this.b.d.k0();
    }

    @Override
    public final void f() {
        cm6 cm6Var = this.b.d;
        cm6Var.m0 = new wu5(this.a.getContext(), cm6Var.e, cm6Var.d, cm6Var.l0, cm6Var, cm6Var.n, true, cm6Var.h);
        cm6Var.m0.show();
    }

    @Override
    public final void b() {
    }

    @Override
    public final void g() {
    }
}
