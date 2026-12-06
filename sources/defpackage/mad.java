package defpackage;

import android.view.WindowInsets;
public class mad extends pad {
    public final WindowInsets.Builder c;

    public mad(zad zadVar) {
        super(zadVar);
        WindowInsets.Builder h;
        WindowInsets g = zadVar.g();
        if (g != null) {
            h = cm1.i(g);
        } else {
            h = cm1.h();
        }
        this.c = h;
    }

    @Override
    public zad b() {
        a();
        zad h = zad.h(null, this.c.build());
        h.a.q(this.b);
        return h;
    }

    @Override
    public void d(uu5 uu5Var) {
        this.c.setMandatorySystemGestureInsets(uu5Var.d());
    }

    @Override
    public void e(uu5 uu5Var) {
        this.c.setStableInsets(uu5Var.d());
    }

    @Override
    public void f(uu5 uu5Var) {
        this.c.setSystemGestureInsets(uu5Var.d());
    }

    @Override
    public void g(uu5 uu5Var) {
        this.c.setSystemWindowInsets(uu5Var.d());
    }

    @Override
    public void h(uu5 uu5Var) {
        this.c.setTappableElementInsets(uu5Var.d());
    }

    public mad() {
        this.c = cm1.h();
    }
}
