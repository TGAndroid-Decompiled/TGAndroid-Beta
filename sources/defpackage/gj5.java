package defpackage;

import android.content.Context;
public final class gj5 extends su4 {
    public final pj5 r;

    public gj5(pj5 pj5Var, Context context, int i) {
        super(context, i);
        this.r = pj5Var;
    }

    @Override
    public final void a(wj5 wj5Var) {
        super.a(wj5Var);
        this.r.w0();
    }

    @Override
    public final void b() {
        super.b();
        this.r.w0();
    }

    @Override
    public final void c(wj5 wj5Var) {
        pj5 pj5Var = this.r;
        if (wj5Var == pj5Var.Y) {
            pj5Var.Y = null;
        }
        if (wj5Var == pj5Var.Z) {
            pj5Var.Z = null;
        }
        super.c(wj5Var);
        pj5Var.w0();
    }
}
