package defpackage;

import android.view.WindowInsets;
public class eqd extends hqd {
    public final WindowInsets.Builder c;

    public eqd(rqd rqdVar) {
        super(rqdVar);
        WindowInsets.Builder h;
        WindowInsets g = rqdVar.g();
        if (g != null) {
            h = ay1.i(g);
        } else {
            h = ay1.h();
        }
        this.c = h;
    }

    @Override
    public rqd b() {
        a();
        rqd h = rqd.h(null, this.c.build());
        h.a.q(this.b);
        return h;
    }

    @Override
    public void e(b36 b36Var) {
        this.c.setMandatorySystemGestureInsets(b36Var.d());
    }

    @Override
    public void f(b36 b36Var) {
        this.c.setStableInsets(b36Var.d());
    }

    @Override
    public void g(b36 b36Var) {
        this.c.setSystemGestureInsets(b36Var.d());
    }

    @Override
    public void h(b36 b36Var) {
        this.c.setSystemWindowInsets(b36Var.d());
    }

    @Override
    public void i(b36 b36Var) {
        this.c.setTappableElementInsets(b36Var.d());
    }

    public eqd() {
        this.c = ay1.h();
    }
}
