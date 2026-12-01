package defpackage;

import android.content.Context;
import android.view.View;
public final class tm2 extends bdc {
    public static final int b = 0;

    static {
        bdc.h(new bdc());
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        view.requestLayout();
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        um2 um2Var = new um2(context, vsbVar, (byte) 0);
        um2Var.setIsSingleCell(true);
        um2Var.setViewType(35);
        return um2Var;
    }

    @Override
    public final boolean e(cdc cdcVar, cdc cdcVar2) {
        if (cdcVar.d == cdcVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
