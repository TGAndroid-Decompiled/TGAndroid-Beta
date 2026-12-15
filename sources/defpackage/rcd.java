package defpackage;

import android.view.WindowInsets;
public class rcd extends ucd {
    public final WindowInsets.Builder c;

    public rcd(edd eddVar) {
        super(eddVar);
        WindowInsets.Builder h;
        WindowInsets g = eddVar.g();
        if (g != null) {
            h = iw1.i(g);
        } else {
            h = iw1.h();
        }
        this.c = h;
    }

    @Override
    public edd b() {
        a();
        edd h = edd.h(null, this.c.build());
        h.a.q(this.b);
        return h;
    }

    @Override
    public void e(sw5 sw5Var) {
        this.c.setMandatorySystemGestureInsets(sw5Var.d());
    }

    @Override
    public void f(sw5 sw5Var) {
        this.c.setStableInsets(sw5Var.d());
    }

    @Override
    public void g(sw5 sw5Var) {
        this.c.setSystemGestureInsets(sw5Var.d());
    }

    @Override
    public void h(sw5 sw5Var) {
        this.c.setSystemWindowInsets(sw5Var.d());
    }

    @Override
    public void i(sw5 sw5Var) {
        this.c.setTappableElementInsets(sw5Var.d());
    }

    public rcd() {
        this.c = iw1.h();
    }
}
