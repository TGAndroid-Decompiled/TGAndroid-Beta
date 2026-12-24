package defpackage;

import android.content.Context;
public final class vo5 extends sz4 {
    public final ep5 r;

    public vo5(ep5 ep5Var, Context context, int i) {
        super(context, i);
        this.r = ep5Var;
    }

    @Override
    public final void a(lp5 lp5Var) {
        super.a(lp5Var);
        this.r.D0();
    }

    @Override
    public final void b() {
        super.b();
        this.r.D0();
    }

    @Override
    public final void c(lp5 lp5Var) {
        ep5 ep5Var = this.r;
        if (lp5Var == ep5Var.b0) {
            ep5Var.b0 = null;
        }
        if (lp5Var == ep5Var.c0) {
            ep5Var.c0 = null;
        }
        super.c(lp5Var);
        ep5Var.D0();
    }
}
