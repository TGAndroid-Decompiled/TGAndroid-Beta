package defpackage;

import android.content.Context;
import android.view.View;
public final class k94 extends aec {
    static {
        aec.h(new aec());
    }

    public static bec i(String str, CharSequence charSequence, int i) {
        bec L = bec.L(k94.class);
        L.b = false;
        L.A = i;
        L.m = str;
        L.n = charSequence;
        return L;
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        ((l94) view).a(becVar.A, becVar.m, becVar.n);
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new l94(0, rtbVar, context);
    }
}
