package defpackage;

import android.view.WindowInsets;
public class add extends ddd {
    public final WindowInsets.Builder c;

    public add(ndd nddVar) {
        super(nddVar);
        WindowInsets.Builder h;
        WindowInsets g = nddVar.g();
        if (g != null) {
            h = iw1.i(g);
        } else {
            h = iw1.h();
        }
        this.c = h;
    }

    @Override
    public ndd b() {
        a();
        ndd h = ndd.h(null, this.c.build());
        h.a.q(this.b);
        return h;
    }

    @Override
    public void e(uw5 uw5Var) {
        this.c.setMandatorySystemGestureInsets(uw5Var.d());
    }

    @Override
    public void f(uw5 uw5Var) {
        this.c.setStableInsets(uw5Var.d());
    }

    @Override
    public void g(uw5 uw5Var) {
        this.c.setSystemGestureInsets(uw5Var.d());
    }

    @Override
    public void h(uw5 uw5Var) {
        this.c.setSystemWindowInsets(uw5Var.d());
    }

    @Override
    public void i(uw5 uw5Var) {
        this.c.setTappableElementInsets(uw5Var.d());
    }

    public add() {
        this.c = iw1.h();
    }
}
