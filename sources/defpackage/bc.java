package defpackage;

import android.content.Context;
import android.view.View;
public final class bc extends xkc {
    static {
        xkc.h(new xkc());
    }

    public static ykc i(int i, int i2, CharSequence charSequence, String str) {
        ykc M = ykc.M(bc.class);
        M.d = i;
        M.A = i2;
        M.k = 2131231110;
        M.m = charSequence;
        M.n = str;
        return M;
    }

    @Override
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        ((cc) view).a(ykcVar.A, ykcVar.k, ykcVar.m, ykcVar.n);
    }

    @Override
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new cc(context, k0cVar);
    }
}
