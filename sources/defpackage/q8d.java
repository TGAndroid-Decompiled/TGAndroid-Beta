package defpackage;

import android.view.WindowInsets;
public class q8d extends t8d {
    public final WindowInsets.Builder c;

    public q8d(d9d d9dVar) {
        super(d9dVar);
        WindowInsets.Builder h;
        WindowInsets g = d9dVar.g();
        if (g != null) {
            h = xl1.i(g);
        } else {
            h = xl1.h();
        }
        this.c = h;
    }

    @Override
    public d9d b() {
        a();
        d9d h = d9d.h(null, this.c.build());
        h.a.q(this.b);
        return h;
    }

    @Override
    public void d(gu5 gu5Var) {
        this.c.setMandatorySystemGestureInsets(gu5Var.d());
    }

    @Override
    public void e(gu5 gu5Var) {
        this.c.setStableInsets(gu5Var.d());
    }

    @Override
    public void f(gu5 gu5Var) {
        this.c.setSystemGestureInsets(gu5Var.d());
    }

    @Override
    public void g(gu5 gu5Var) {
        this.c.setSystemWindowInsets(gu5Var.d());
    }

    @Override
    public void h(gu5 gu5Var) {
        this.c.setTappableElementInsets(gu5Var.d());
    }

    public q8d() {
        this.c = xl1.h();
    }
}
