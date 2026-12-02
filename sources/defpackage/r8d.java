package defpackage;

import android.view.WindowInsets;
public class r8d extends u8d {
    public final WindowInsets.Builder c;

    public r8d(e9d e9dVar) {
        super(e9dVar);
        WindowInsets.Builder h;
        WindowInsets g = e9dVar.g();
        if (g != null) {
            h = wl1.i(g);
        } else {
            h = wl1.h();
        }
        this.c = h;
    }

    @Override
    public e9d b() {
        a();
        e9d h = e9d.h(null, this.c.build());
        h.a.q(this.b);
        return h;
    }

    @Override
    public void d(fu5 fu5Var) {
        this.c.setMandatorySystemGestureInsets(fu5Var.d());
    }

    @Override
    public void e(fu5 fu5Var) {
        this.c.setStableInsets(fu5Var.d());
    }

    @Override
    public void f(fu5 fu5Var) {
        this.c.setSystemGestureInsets(fu5Var.d());
    }

    @Override
    public void g(fu5 fu5Var) {
        this.c.setSystemWindowInsets(fu5Var.d());
    }

    @Override
    public void h(fu5 fu5Var) {
        this.c.setTappableElementInsets(fu5Var.d());
    }

    public r8d() {
        this.c = wl1.h();
    }
}
