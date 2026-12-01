package defpackage;

import android.content.Context;
import android.view.View;
public final class tm2 extends edc {
    public static final int b = 0;

    static {
        edc.h(new edc());
    }

    @Override
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        view.requestLayout();
    }

    @Override
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        um2 um2Var = new um2(context, ysbVar, (byte) 0);
        um2Var.setIsSingleCell(true);
        um2Var.setViewType(35);
        return um2Var;
    }

    @Override
    public final boolean e(fdc fdcVar, fdc fdcVar2) {
        if (fdcVar.d == fdcVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
