package defpackage;

import android.view.WindowInsets;
public class gad extends jad {
    public final WindowInsets.Builder c;

    public gad(tad tadVar) {
        super(tadVar);
        WindowInsets.Builder h;
        WindowInsets g = tadVar.g();
        if (g != null) {
            h = wl1.i(g);
        } else {
            h = wl1.h();
        }
        this.c = h;
    }

    @Override
    public tad b() {
        a();
        tad h = tad.h(null, this.c.build());
        h.a.q(this.b);
        return h;
    }

    @Override
    public void d(nu5 nu5Var) {
        this.c.setMandatorySystemGestureInsets(nu5Var.d());
    }

    @Override
    public void e(nu5 nu5Var) {
        this.c.setStableInsets(nu5Var.d());
    }

    @Override
    public void f(nu5 nu5Var) {
        this.c.setSystemGestureInsets(nu5Var.d());
    }

    @Override
    public void g(nu5 nu5Var) {
        this.c.setSystemWindowInsets(nu5Var.d());
    }

    @Override
    public void h(nu5 nu5Var) {
        this.c.setTappableElementInsets(nu5Var.d());
    }

    public gad() {
        this.c = wl1.h();
    }
}
