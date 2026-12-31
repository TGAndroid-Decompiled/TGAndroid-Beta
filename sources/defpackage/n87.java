package defpackage;
public final class n87 extends bte {
    public final s87 w0;

    public n87(s87 s87Var) {
        this.w0 = s87Var;
        this.g0 = s87Var.g0.J;
    }

    @Override
    public final void H(int i, int i2, z77 z77Var) {
        nu1 nu1Var;
        z77 z77Var2;
        s87 s87Var = this.w0;
        n87 n87Var = s87Var.e;
        int i3 = n87Var.v - n87Var.u;
        y87 y87Var = s87Var.g0;
        if (i3 > gg7.w1(y87Var.x).r4.f2.f()) {
            s87Var.f();
            return;
        }
        d87 d87Var = y87Var.d;
        d87Var.e = n87Var.u;
        d87Var.f = n87Var.v;
        z77 a = s87Var.a(z77Var);
        if (a != null && ((nu1Var = y87Var.d.d) == null || nu1Var.m || (z77Var2 = nu1Var.a) == null || z77Var2.j1() != a.j1())) {
            y87Var.d.d = nu1.b(i, i2, a);
        }
        y87Var.b();
        y87Var.a(true);
    }

    @Override
    public final boolean a() {
        z77 a;
        fac facVar;
        s87 s87Var = this.w0;
        if (s87Var.a == 0 && (a = s87Var.a(null)) != null && (facVar = a.k) != null && facVar.rich_message != null) {
            return false;
        }
        d87 d87Var = s87Var.g0.d;
        if (d87Var != null && d87Var.s) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean d() {
        z77 a;
        fac facVar;
        s87 s87Var = this.w0;
        int i = s87Var.a;
        if (i == 0 && !s87Var.g0.d.i) {
            if (i != 0 || (a = s87Var.a(null)) == null || (facVar = a.k) == null || facVar.rich_message == null || kp9.c(s87Var.a(null))) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final wue p() {
        return this.g0;
    }

    @Override
    public final void v() {
        super.v();
        pv pvVar = this.w0.f;
        if (pvVar != null) {
            pvVar.invalidate();
        }
    }

    @Override
    public final boolean y(z77 z77Var) {
        s87 s87Var = this.w0;
        if (s87Var.a == 0 && !s87Var.g0.d.i && w()) {
            return true;
        }
        return false;
    }
}
