package defpackage;

import android.content.Context;
import android.view.View;
public final class hn2 extends aec {
    public static final int b = 0;

    static {
        aec.h(new aec());
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        view.requestLayout();
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        in2 in2Var = new in2(context, rtbVar, (byte) 0);
        in2Var.setIsSingleCell(true);
        in2Var.setViewType(35);
        return in2Var;
    }

    @Override
    public final boolean e(bec becVar, bec becVar2) {
        if (becVar.d == becVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
