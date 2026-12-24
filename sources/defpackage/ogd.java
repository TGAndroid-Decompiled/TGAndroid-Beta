package defpackage;

import android.view.WindowInsets;
public class ogd extends rgd {
    public final WindowInsets.Builder c;

    public ogd(bhd bhdVar) {
        super(bhdVar);
        WindowInsets.Builder h;
        WindowInsets g = bhdVar.g();
        if (g != null) {
            h = bw1.i(g);
        } else {
            h = bw1.h();
        }
        this.c = h;
    }

    @Override
    public bhd b() {
        a();
        bhd h = bhd.h(null, this.c.build());
        h.a.q(this.b);
        return h;
    }

    @Override
    public void e(hx5 hx5Var) {
        this.c.setMandatorySystemGestureInsets(hx5Var.d());
    }

    @Override
    public void f(hx5 hx5Var) {
        this.c.setStableInsets(hx5Var.d());
    }

    @Override
    public void g(hx5 hx5Var) {
        this.c.setSystemGestureInsets(hx5Var.d());
    }

    @Override
    public void h(hx5 hx5Var) {
        this.c.setSystemWindowInsets(hx5Var.d());
    }

    @Override
    public void i(hx5 hx5Var) {
        this.c.setTappableElementInsets(hx5Var.d());
    }

    public ogd() {
        this.c = bw1.h();
    }
}
