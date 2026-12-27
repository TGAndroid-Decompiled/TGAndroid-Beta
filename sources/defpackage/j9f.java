package defpackage;

import android.view.WindowInsets;
public class j9f extends m9f {
    public final WindowInsets.Builder c;

    public j9f(w9f w9fVar) {
        super(w9fVar);
        WindowInsets.Builder h;
        WindowInsets g = w9fVar.g();
        if (g != null) {
            h = tx1.i(g);
        } else {
            h = tx1.h();
        }
        this.c = h;
    }

    @Override
    public w9f b() {
        a();
        w9f h = w9f.h(null, this.c.build());
        h.a.q(this.b);
        return h;
    }

    @Override
    public void e(t26 t26Var) {
        this.c.setMandatorySystemGestureInsets(t26Var.d());
    }

    @Override
    public void f(t26 t26Var) {
        this.c.setStableInsets(t26Var.d());
    }

    @Override
    public void g(t26 t26Var) {
        this.c.setSystemGestureInsets(t26Var.d());
    }

    @Override
    public void h(t26 t26Var) {
        this.c.setSystemWindowInsets(t26Var.d());
    }

    @Override
    public void i(t26 t26Var) {
        this.c.setTappableElementInsets(t26Var.d());
    }

    public j9f() {
        this.c = tx1.h();
    }
}
