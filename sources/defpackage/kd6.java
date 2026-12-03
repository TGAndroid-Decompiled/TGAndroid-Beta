package defpackage;

import android.content.Context;
import android.view.View;
public final class kd6 extends aec {
    public static final int b = 0;

    static {
        aec.h(new aec());
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        ((ld6) view).set((nd6) becVar.H);
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new ld6(context);
    }

    @Override
    public final boolean e(bec becVar, bec becVar2) {
        if (becVar.H == becVar2.H) {
            return true;
        }
        return false;
    }
}
