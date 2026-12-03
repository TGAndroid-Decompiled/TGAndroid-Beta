package defpackage;

import android.content.Context;
import android.view.View;
public final class ei9 extends aec {
    static {
        aec.h(new aec());
    }

    public static bec i(String str) {
        bec L = bec.L(ei9.class);
        L.m = str;
        return L;
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        ((fi9) view).set(becVar.m);
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new fi9(context, rtbVar);
    }
}
