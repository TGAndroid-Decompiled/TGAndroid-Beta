package defpackage;

import android.content.Context;
import android.view.View;
public final class vj9 extends bdc {
    public static final int b = 0;

    static {
        bdc.h(new bdc());
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        wj9 wj9Var = (wj9) view;
        xk0 xk0Var = (xk0) cdcVar.H;
        wj9Var.a = xk0Var;
        wj9Var.F = (uj9) cdcVar.I;
        wj9Var.c(xk0Var);
        wj9Var.i();
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        wj9 wj9Var = new wj9(i, vsbVar, context);
        wj9Var.setBackground(new kl9(zsb.v0(zsb.d6, vsbVar)));
        return wj9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
