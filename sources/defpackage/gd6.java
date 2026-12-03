package defpackage;

import android.content.Context;
import android.view.View;
public final class gd6 extends aec {
    public static final int b = 0;

    static {
        aec.h(new aec());
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        ((hd6) view).set((md6) becVar.H);
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        hd6 hd6Var = new hd6(i, context, false);
        hd6Var.setLayoutParams(new ad9(-2, -2));
        return hd6Var;
    }

    @Override
    public final boolean e(bec becVar, bec becVar2) {
        if (becVar.H == becVar2.H) {
            return true;
        }
        return false;
    }
}
