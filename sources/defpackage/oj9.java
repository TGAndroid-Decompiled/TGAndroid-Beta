package defpackage;

import android.content.Context;
import android.view.View;
public final class oj9 extends bdc {
    public static final int b = 0;

    static {
        bdc.h(new bdc());
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        ((pj9) view).i((xk0) cdcVar.H, (ym9) cdcVar.I);
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        pj9 pj9Var = new pj9(i, vsbVar, context);
        pj9Var.setBackground(new kl9(zsb.v0(zsb.d6, vsbVar)));
        return pj9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
