package defpackage;

import android.content.Context;
import android.view.View;
public final class mc6 extends gdc {
    public static final int b = 0;

    static {
        gdc.h(new gdc());
    }

    @Override
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        ((nc6) view).set((sc6) hdcVar.H);
    }

    @Override
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        nc6 nc6Var = new nc6(i, context, false);
        nc6Var.setLayoutParams(new lc9(-2, -2));
        return nc6Var;
    }

    @Override
    public final boolean e(hdc hdcVar, hdc hdcVar2) {
        if (hdcVar.H == hdcVar2.H) {
            return true;
        }
        return false;
    }
}
