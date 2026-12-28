package defpackage;

import android.content.Context;
public final class bj5 extends mv4 {
    public final jj5 r;

    public bj5(jj5 jj5Var, Context context, int i) {
        super(context, i);
        this.r = jj5Var;
    }

    @Override
    public final void a(pj5 pj5Var) {
        super.a(pj5Var);
        this.r.D0();
    }

    @Override
    public final void b() {
        super.b();
        this.r.D0();
    }

    @Override
    public final void c(pj5 pj5Var) {
        jj5 jj5Var = this.r;
        if (pj5Var == jj5Var.b0) {
            jj5Var.b0 = null;
        }
        if (pj5Var == jj5Var.c0) {
            jj5Var.c0 = null;
        }
        super.c(pj5Var);
        jj5Var.D0();
    }
}
