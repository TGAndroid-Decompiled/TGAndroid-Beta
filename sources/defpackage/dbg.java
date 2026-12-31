package defpackage;

import android.view.WindowInsets;
public class dbg extends gbg {
    public final WindowInsets.Builder c;

    public dbg(qbg qbgVar) {
        super(qbgVar);
        WindowInsets.Builder h;
        WindowInsets g = qbgVar.g();
        if (g != null) {
            h = yu1.i(g);
        } else {
            h = yu1.h();
        }
        this.c = h;
    }

    @Override
    public qbg b() {
        a();
        qbg h = qbg.h(null, this.c.build());
        h.a.q(this.b);
        return h;
    }

    @Override
    public void e(ut5 ut5Var) {
        this.c.setMandatorySystemGestureInsets(ut5Var.d());
    }

    @Override
    public void f(ut5 ut5Var) {
        this.c.setStableInsets(ut5Var.d());
    }

    @Override
    public void g(ut5 ut5Var) {
        this.c.setSystemGestureInsets(ut5Var.d());
    }

    @Override
    public void h(ut5 ut5Var) {
        this.c.setSystemWindowInsets(ut5Var.d());
    }

    @Override
    public void i(ut5 ut5Var) {
        this.c.setTappableElementInsets(ut5Var.d());
    }

    public dbg() {
        this.c = yu1.h();
    }
}
