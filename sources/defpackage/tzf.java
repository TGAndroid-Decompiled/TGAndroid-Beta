package defpackage;

import android.view.WindowInsets;
public class tzf extends wzf {
    public final WindowInsets.Builder c;

    public tzf(g0g g0gVar) {
        super(g0gVar);
        WindowInsets.Builder h;
        WindowInsets g = g0gVar.g();
        if (g != null) {
            h = aw1.i(g);
        } else {
            h = aw1.h();
        }
        this.c = h;
    }

    @Override
    public g0g b() {
        a();
        g0g h = g0g.h(null, this.c.build());
        h.a.q(this.b);
        return h;
    }

    @Override
    public void e(dx5 dx5Var) {
        this.c.setMandatorySystemGestureInsets(dx5Var.d());
    }

    @Override
    public void f(dx5 dx5Var) {
        this.c.setStableInsets(dx5Var.d());
    }

    @Override
    public void g(dx5 dx5Var) {
        this.c.setSystemGestureInsets(dx5Var.d());
    }

    @Override
    public void h(dx5 dx5Var) {
        this.c.setSystemWindowInsets(dx5Var.d());
    }

    @Override
    public void i(dx5 dx5Var) {
        this.c.setTappableElementInsets(dx5Var.d());
    }

    public tzf() {
        this.c = aw1.h();
    }
}
