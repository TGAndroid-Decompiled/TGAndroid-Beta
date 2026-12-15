package defpackage;

import android.content.Context;
import android.view.View;
public final class bc extends yhc {
    static {
        yhc.h(new yhc());
    }

    public static zhc i(int i, int i2, CharSequence charSequence, String str) {
        zhc M = zhc.M(bc.class);
        M.d = i;
        M.A = i2;
        M.k = 2131231110;
        M.m = charSequence;
        M.n = str;
        return M;
    }

    @Override
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        ((cc) view).a(zhcVar.A, zhcVar.k, zhcVar.m, zhcVar.n);
    }

    @Override
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new cc(context, rxbVar);
    }
}
