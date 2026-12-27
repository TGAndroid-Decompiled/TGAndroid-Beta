package defpackage;

import android.content.Context;
public final class mo5 extends mz4 {
    public final vo5 r;

    public mo5(vo5 vo5Var, Context context, int i) {
        super(context, i);
        this.r = vo5Var;
    }

    @Override
    public final void a(cp5 cp5Var) {
        super.a(cp5Var);
        this.r.D0();
    }

    @Override
    public final void b() {
        super.b();
        this.r.D0();
    }

    @Override
    public final void c(cp5 cp5Var) {
        vo5 vo5Var = this.r;
        if (cp5Var == vo5Var.b0) {
            vo5Var.b0 = null;
        }
        if (cp5Var == vo5Var.c0) {
            vo5Var.c0 = null;
        }
        super.c(cp5Var);
        vo5Var.D0();
    }
}
