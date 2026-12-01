package defpackage;

import android.content.Context;
import android.view.View;
public final class cr9 extends gdc {
    public static final int b = 0;

    static {
        gdc.h(new gdc());
    }

    @Override
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        ((er9) view).d((xk0) hdcVar.H, (br9) hdcVar.I, hdcVar.s);
    }

    @Override
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        er9 er9Var = new er9(context, atbVar);
        er9Var.setBackground(new ol9(etb.v0(etb.d6, atbVar)));
        return er9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
