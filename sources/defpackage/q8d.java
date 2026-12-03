package defpackage;

import android.view.WindowInsets;
public class q8d extends t8d {
    public final WindowInsets.Builder c;

    public q8d(d9d d9dVar) {
        super(d9dVar);
        WindowInsets.Builder h;
        WindowInsets g = d9dVar.g();
        if (g != null) {
            h = wl1.i(g);
        } else {
            h = wl1.h();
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
    public void d(eu5 eu5Var) {
        this.c.setMandatorySystemGestureInsets(eu5Var.d());
    }

    @Override
    public void e(eu5 eu5Var) {
        this.c.setStableInsets(eu5Var.d());
    }

    @Override
    public void f(eu5 eu5Var) {
        this.c.setSystemGestureInsets(eu5Var.d());
    }

    @Override
    public void g(eu5 eu5Var) {
        this.c.setSystemWindowInsets(eu5Var.d());
    }

    @Override
    public void h(eu5 eu5Var) {
        this.c.setTappableElementInsets(eu5Var.d());
    }

    public q8d() {
        this.c = wl1.h();
    }
}
