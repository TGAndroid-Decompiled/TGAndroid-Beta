package defpackage;

import android.content.Context;
import android.view.View;
public final class qc6 extends gdc {
    public static final int b = 0;

    static {
        gdc.h(new gdc());
    }

    @Override
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        ((rc6) view).set((tc6) hdcVar.H);
    }

    @Override
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new rc6(context);
    }

    @Override
    public final boolean e(hdc hdcVar, hdc hdcVar2) {
        if (hdcVar.H == hdcVar2.H) {
            return true;
        }
        return false;
    }
}
