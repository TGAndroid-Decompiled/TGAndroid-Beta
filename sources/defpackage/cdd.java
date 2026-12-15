package defpackage;

import android.view.WindowInsets;
public class cdd extends fdd {
    public final WindowInsets.Builder c;

    public cdd(pdd pddVar) {
        super(pddVar);
        WindowInsets.Builder h;
        WindowInsets g = pddVar.g();
        if (g != null) {
            h = iw1.i(g);
        } else {
            h = iw1.h();
        }
        this.c = h;
    }

    @Override
    public pdd b() {
        a();
        pdd h = pdd.h(null, this.c.build());
        h.a.q(this.b);
        return h;
    }

    @Override
    public void e(vw5 vw5Var) {
        this.c.setMandatorySystemGestureInsets(vw5Var.d());
    }

    @Override
    public void f(vw5 vw5Var) {
        this.c.setStableInsets(vw5Var.d());
    }

    @Override
    public void g(vw5 vw5Var) {
        this.c.setSystemGestureInsets(vw5Var.d());
    }

    @Override
    public void h(vw5 vw5Var) {
        this.c.setSystemWindowInsets(vw5Var.d());
    }

    @Override
    public void i(vw5 vw5Var) {
        this.c.setTappableElementInsets(vw5Var.d());
    }

    public cdd() {
        this.c = iw1.h();
    }
}
