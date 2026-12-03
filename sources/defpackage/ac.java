package defpackage;

import android.content.Context;
import android.view.View;
public final class ac extends aec {
    static {
        aec.h(new aec());
    }

    public static bec i(int i, String str, String str2) {
        bec L = bec.L(ac.class);
        L.k = i;
        L.m = str;
        L.n = str2;
        return L;
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        ((bc) view).a(becVar.k, becVar.m, becVar.n);
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new bc(rtbVar, context, false);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
