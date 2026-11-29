package defpackage;

import android.view.WindowInsets;
public class g5d extends j5d {
    public final WindowInsets.Builder c;

    public g5d(t5d t5dVar) {
        super(t5dVar);
        WindowInsets.Builder h;
        WindowInsets g = t5dVar.g();
        if (g != null) {
            h = vl1.i(g);
        } else {
            h = vl1.h();
        }
        this.c = h;
    }

    @Override
    public t5d b() {
        a();
        t5d h = t5d.h(null, this.c.build());
        h.a.q(this.b);
        return h;
    }

    @Override
    public void d(gs5 gs5Var) {
        this.c.setMandatorySystemGestureInsets(gs5Var.d());
    }

    @Override
    public void e(gs5 gs5Var) {
        this.c.setStableInsets(gs5Var.d());
    }

    @Override
    public void f(gs5 gs5Var) {
        this.c.setSystemGestureInsets(gs5Var.d());
    }

    @Override
    public void g(gs5 gs5Var) {
        this.c.setSystemWindowInsets(gs5Var.d());
    }

    @Override
    public void h(gs5 gs5Var) {
        this.c.setTappableElementInsets(gs5Var.d());
    }

    public g5d() {
        this.c = vl1.h();
    }
}
