package defpackage;

import android.view.WindowInsets;
public class o3g extends r3g {
    public final WindowInsets.Builder c;

    public o3g(b4g b4gVar) {
        super(b4gVar);
        WindowInsets.Builder h;
        WindowInsets g = b4gVar.g();
        if (g != null) {
            h = aw1.i(g);
        } else {
            h = aw1.h();
        }
        this.c = h;
    }

    @Override
    public b4g b() {
        a();
        b4g h = b4g.h(null, this.c.build());
        h.a.q(this.b);
        return h;
    }

    @Override
    public void e(ex5 ex5Var) {
        this.c.setMandatorySystemGestureInsets(ex5Var.d());
    }

    @Override
    public void f(ex5 ex5Var) {
        this.c.setStableInsets(ex5Var.d());
    }

    @Override
    public void g(ex5 ex5Var) {
        this.c.setSystemGestureInsets(ex5Var.d());
    }

    @Override
    public void h(ex5 ex5Var) {
        this.c.setSystemWindowInsets(ex5Var.d());
    }

    @Override
    public void i(ex5 ex5Var) {
        this.c.setTappableElementInsets(ex5Var.d());
    }

    public o3g() {
        this.c = aw1.h();
    }
}
