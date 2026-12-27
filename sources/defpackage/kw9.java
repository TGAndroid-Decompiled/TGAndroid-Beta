package defpackage;

import android.content.Context;
import android.view.View;
public final class kw9 extends kce {
    public static final int b = 0;

    static {
        kce.h(new kce());
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        lw9 lw9Var = (lw9) view;
        jn0 jn0Var = (jn0) lceVar.H;
        lw9Var.a = jn0Var;
        lw9Var.I = (jw9) lceVar.I;
        lw9Var.c(jn0Var);
        lw9Var.j();
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        lw9 lw9Var = new lw9(i, krdVar, context);
        lw9Var.setBackground(new by9(ord.u0(ord.X5, krdVar)));
        return lw9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
