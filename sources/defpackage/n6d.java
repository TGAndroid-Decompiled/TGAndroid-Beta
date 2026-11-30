package defpackage;

import android.view.WindowInsets;
public class n6d extends q6d {
    public final WindowInsets.Builder c;

    public n6d(a7d a7dVar) {
        super(a7dVar);
        WindowInsets.Builder h;
        WindowInsets g = a7dVar.g();
        if (g != null) {
            h = xk1.i(g);
        } else {
            h = xk1.h();
        }
        this.c = h;
    }

    @Override
    public a7d b() {
        a();
        a7d h = a7d.h(null, this.c.build());
        h.a.q(this.b);
        return h;
    }

    @Override
    public void d(os5 os5Var) {
        this.c.setMandatorySystemGestureInsets(os5Var.d());
    }

    @Override
    public void e(os5 os5Var) {
        this.c.setStableInsets(os5Var.d());
    }

    @Override
    public void f(os5 os5Var) {
        this.c.setSystemGestureInsets(os5Var.d());
    }

    @Override
    public void g(os5 os5Var) {
        this.c.setSystemWindowInsets(os5Var.d());
    }

    @Override
    public void h(os5 os5Var) {
        this.c.setTappableElementInsets(os5Var.d());
    }

    public n6d() {
        this.c = xk1.h();
    }
}
