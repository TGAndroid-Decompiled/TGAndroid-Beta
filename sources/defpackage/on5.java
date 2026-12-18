package defpackage;

import android.content.Context;
public final class on5 extends oy4 {
    public final xn5 r;

    public on5(xn5 xn5Var, Context context, int i) {
        super(context, i);
        this.r = xn5Var;
    }

    @Override
    public final void a(eo5 eo5Var) {
        super.a(eo5Var);
        this.r.D0();
    }

    @Override
    public final void b() {
        super.b();
        this.r.D0();
    }

    @Override
    public final void c(eo5 eo5Var) {
        xn5 xn5Var = this.r;
        if (eo5Var == xn5Var.b0) {
            xn5Var.b0 = null;
        }
        if (eo5Var == xn5Var.c0) {
            xn5Var.c0 = null;
        }
        super.c(eo5Var);
        xn5Var.D0();
    }
}
