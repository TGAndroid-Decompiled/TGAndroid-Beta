package defpackage;

import android.content.Context;
import android.view.View;
public final class qn2 extends fgc {
    public static final int b = 0;

    static {
        fgc.h(new fgc());
    }

    @Override
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        view.requestLayout();
    }

    @Override
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        rn2 rn2Var = new rn2(context, ewbVar, (byte) 0);
        rn2Var.setIsSingleCell(true);
        rn2Var.setViewType(35);
        return rn2Var;
    }

    @Override
    public final boolean e(ggc ggcVar, ggc ggcVar2) {
        if (ggcVar.d == ggcVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
