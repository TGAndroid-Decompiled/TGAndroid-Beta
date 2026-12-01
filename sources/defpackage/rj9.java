package defpackage;

import android.content.Context;
import android.view.View;
public final class rj9 extends gdc {
    public static final int b = 0;

    static {
        gdc.h(new gdc());
    }

    @Override
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        ((sj9) view).i((xk0) hdcVar.H, (cn9) hdcVar.I);
    }

    @Override
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        sj9 sj9Var = new sj9(i, atbVar, context);
        sj9Var.setBackground(new ol9(etb.v0(etb.d6, atbVar)));
        return sj9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
