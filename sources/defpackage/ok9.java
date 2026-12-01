package defpackage;

import android.content.Context;
import android.view.View;
public final class ok9 extends gdc {
    public static final int b = 0;

    static {
        gdc.h(new gdc());
    }

    @Override
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        pk9 pk9Var = (pk9) view;
        xk0 xk0Var = (xk0) hdcVar.H;
        pk9Var.a = xk0Var;
        pk9Var.w = (gm9) hdcVar.I;
        pk9Var.x = ue6.a0;
        pk9Var.c(xk0Var);
    }

    @Override
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new pk9(context, atbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
