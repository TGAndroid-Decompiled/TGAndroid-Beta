package defpackage;

import android.view.WindowInsets;
public class edd extends hdd {
    public final WindowInsets.Builder c;

    public edd(rdd rddVar) {
        super(rddVar);
        WindowInsets.Builder h;
        WindowInsets g = rddVar.g();
        if (g != null) {
            h = iw1.i(g);
        } else {
            h = iw1.h();
        }
        this.c = h;
    }

    @Override
    public rdd b() {
        a();
        rdd h = rdd.h(null, this.c.build());
        h.a.q(this.b);
        return h;
    }

    @Override
    public void e(xw5 xw5Var) {
        this.c.setMandatorySystemGestureInsets(xw5Var.d());
    }

    @Override
    public void f(xw5 xw5Var) {
        this.c.setStableInsets(xw5Var.d());
    }

    @Override
    public void g(xw5 xw5Var) {
        this.c.setSystemGestureInsets(xw5Var.d());
    }

    @Override
    public void h(xw5 xw5Var) {
        this.c.setSystemWindowInsets(xw5Var.d());
    }

    @Override
    public void i(xw5 xw5Var) {
        this.c.setTappableElementInsets(xw5Var.d());
    }

    public edd() {
        this.c = iw1.h();
    }
}
