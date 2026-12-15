package defpackage;

import android.content.Context;
import android.view.View;
public final class fa4 extends yhc {
    static {
        yhc.h(new yhc());
    }

    public static zhc i(String str, CharSequence charSequence, int i) {
        zhc M = zhc.M(fa4.class);
        M.b = false;
        M.A = i;
        M.m = str;
        M.n = charSequence;
        return M;
    }

    @Override
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        ((ga4) view).a(zhcVar.A, zhcVar.m, zhcVar.n);
    }

    @Override
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new ga4(0, rxbVar, context);
    }
}
