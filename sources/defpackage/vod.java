package defpackage;

import android.view.WindowInsets;
public class vod extends yod {
    public final WindowInsets.Builder c;

    public vod(ipd ipdVar) {
        super(ipdVar);
        WindowInsets.Builder h;
        WindowInsets g = ipdVar.g();
        if (g != null) {
            h = yx1.i(g);
        } else {
            h = yx1.h();
        }
        this.c = h;
    }

    @Override
    public ipd b() {
        a();
        ipd h = ipd.h(null, this.c.build());
        h.a.q(this.b);
        return h;
    }

    @Override
    public void e(x26 x26Var) {
        this.c.setMandatorySystemGestureInsets(x26Var.d());
    }

    @Override
    public void f(x26 x26Var) {
        this.c.setStableInsets(x26Var.d());
    }

    @Override
    public void g(x26 x26Var) {
        this.c.setSystemGestureInsets(x26Var.d());
    }

    @Override
    public void h(x26 x26Var) {
        this.c.setSystemWindowInsets(x26Var.d());
    }

    @Override
    public void i(x26 x26Var) {
        this.c.setTappableElementInsets(x26Var.d());
    }

    public vod() {
        this.c = yx1.h();
    }
}
