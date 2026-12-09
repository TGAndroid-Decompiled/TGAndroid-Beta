package defpackage;

import android.view.WindowInsets;
public class fbd extends ibd {
    public final WindowInsets.Builder c;

    public fbd(sbd sbdVar) {
        super(sbdVar);
        WindowInsets.Builder h;
        WindowInsets g = sbdVar.g();
        if (g != null) {
            h = hm1.i(g);
        } else {
            h = hm1.h();
        }
        this.c = h;
    }

    @Override
    public sbd b() {
        a();
        sbd h = sbd.h(null, this.c.build());
        h.a.q(this.b);
        return h;
    }

    @Override
    public void d(yv5 yv5Var) {
        this.c.setMandatorySystemGestureInsets(yv5Var.d());
    }

    @Override
    public void e(yv5 yv5Var) {
        this.c.setStableInsets(yv5Var.d());
    }

    @Override
    public void f(yv5 yv5Var) {
        this.c.setSystemGestureInsets(yv5Var.d());
    }

    @Override
    public void g(yv5 yv5Var) {
        this.c.setSystemWindowInsets(yv5Var.d());
    }

    @Override
    public void h(yv5 yv5Var) {
        this.c.setTappableElementInsets(yv5Var.d());
    }

    public fbd() {
        this.c = hm1.h();
    }
}
