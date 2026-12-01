package defpackage;

import android.view.WindowInsets;
public class o7d extends r7d {
    public final WindowInsets.Builder c;

    public o7d(b8d b8dVar) {
        super(b8dVar);
        WindowInsets.Builder h;
        WindowInsets g = b8dVar.g();
        if (g != null) {
            h = jl1.i(g);
        } else {
            h = jl1.h();
        }
        this.c = h;
    }

    @Override
    public b8d b() {
        a();
        b8d h = b8d.h(null, this.c.build());
        h.a.q(this.b);
        return h;
    }

    @Override
    public void d(kt5 kt5Var) {
        this.c.setMandatorySystemGestureInsets(kt5Var.d());
    }

    @Override
    public void e(kt5 kt5Var) {
        this.c.setStableInsets(kt5Var.d());
    }

    @Override
    public void f(kt5 kt5Var) {
        this.c.setSystemGestureInsets(kt5Var.d());
    }

    @Override
    public void g(kt5 kt5Var) {
        this.c.setSystemWindowInsets(kt5Var.d());
    }

    @Override
    public void h(kt5 kt5Var) {
        this.c.setTappableElementInsets(kt5Var.d());
    }

    public o7d() {
        this.c = jl1.h();
    }
}
