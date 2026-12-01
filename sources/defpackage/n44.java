package defpackage;

import android.content.Context;
import android.view.View;
public final class n44 extends gdc {
    public static final int b = 0;

    static {
        gdc.h(new gdc());
    }

    @Override
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        o44 o44Var = (o44) view;
        o44Var.n = (vhc) hdcVar.H;
        o44Var.r = hdcVar;
        o44Var.b(hdcVar.A, false);
    }

    @Override
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new o44(context, atbVar);
    }
}
