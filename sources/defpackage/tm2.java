package defpackage;

import android.content.Context;
import android.view.View;
public final class tm2 extends gdc {
    public static final int b = 0;

    static {
        gdc.h(new gdc());
    }

    @Override
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        view.requestLayout();
    }

    @Override
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        um2 um2Var = new um2(context, atbVar, (byte) 0);
        um2Var.setIsSingleCell(true);
        um2Var.setViewType(35);
        return um2Var;
    }

    @Override
    public final boolean e(hdc hdcVar, hdc hdcVar2) {
        if (hdcVar.d == hdcVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
