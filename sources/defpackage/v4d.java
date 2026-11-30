package defpackage;

import android.view.WindowInsets;
public class v4d extends y4d {
    public final WindowInsets.Builder c;

    public v4d(i5d i5dVar) {
        super(i5dVar);
        WindowInsets.Builder h;
        WindowInsets g = i5dVar.g();
        if (g != null) {
            h = xk1.i(g);
        } else {
            h = xk1.h();
        }
        this.c = h;
    }

    @Override
    public i5d b() {
        a();
        i5d h = i5d.h(null, this.c.build());
        h.a.q(this.b);
        return h;
    }

    @Override
    public void d(lr5 lr5Var) {
        this.c.setMandatorySystemGestureInsets(lr5Var.d());
    }

    @Override
    public void e(lr5 lr5Var) {
        this.c.setStableInsets(lr5Var.d());
    }

    @Override
    public void f(lr5 lr5Var) {
        this.c.setSystemGestureInsets(lr5Var.d());
    }

    @Override
    public void g(lr5 lr5Var) {
        this.c.setSystemWindowInsets(lr5Var.d());
    }

    @Override
    public void h(lr5 lr5Var) {
        this.c.setTappableElementInsets(lr5Var.d());
    }

    public v4d() {
        this.c = xk1.h();
    }
}
