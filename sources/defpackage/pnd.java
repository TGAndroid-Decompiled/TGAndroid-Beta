package defpackage;

import android.view.WindowInsets;
public class pnd extends snd {
    public final WindowInsets.Builder c;

    public pnd(cod codVar) {
        super(codVar);
        WindowInsets.Builder h;
        WindowInsets g = codVar.g();
        if (g != null) {
            h = bx1.i(g);
        } else {
            h = bx1.h();
        }
        this.c = h;
    }

    @Override
    public cod b() {
        a();
        cod h = cod.h(null, this.c.build());
        h.a.q(this.b);
        return h;
    }

    @Override
    public void e(u16 u16Var) {
        this.c.setMandatorySystemGestureInsets(u16Var.d());
    }

    @Override
    public void f(u16 u16Var) {
        this.c.setStableInsets(u16Var.d());
    }

    @Override
    public void g(u16 u16Var) {
        this.c.setSystemGestureInsets(u16Var.d());
    }

    @Override
    public void h(u16 u16Var) {
        this.c.setSystemWindowInsets(u16Var.d());
    }

    @Override
    public void i(u16 u16Var) {
        this.c.setTappableElementInsets(u16Var.d());
    }

    public pnd() {
        this.c = bx1.h();
    }
}
