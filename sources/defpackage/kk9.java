package defpackage;

import android.content.Context;
import android.view.View;
public final class kk9 extends bdc {
    public static final int b = 0;

    static {
        bdc.h(new bdc());
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        lk9 lk9Var = (lk9) view;
        xk0 xk0Var = (xk0) cdcVar.H;
        lk9Var.a = xk0Var;
        lk9Var.w = (cm9) cdcVar.I;
        lk9Var.x = ue6.a0;
        lk9Var.c(xk0Var);
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        return new lk9(context, vsbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
