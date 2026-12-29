package defpackage;

import android.content.Context;
public final class dj5 extends nv4 {
    public final lj5 r;

    public dj5(lj5 lj5Var, Context context, int i) {
        super(context, i);
        this.r = lj5Var;
    }

    @Override
    public final void a(rj5 rj5Var) {
        super.a(rj5Var);
        this.r.D0();
    }

    @Override
    public final void b() {
        super.b();
        this.r.D0();
    }

    @Override
    public final void c(rj5 rj5Var) {
        lj5 lj5Var = this.r;
        if (rj5Var == lj5Var.b0) {
            lj5Var.b0 = null;
        }
        if (rj5Var == lj5Var.c0) {
            lj5Var.c0 = null;
        }
        super.c(rj5Var);
        lj5Var.D0();
    }
}
