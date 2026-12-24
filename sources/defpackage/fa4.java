package defpackage;

import android.content.Context;
import android.view.View;
public final class fa4 extends xkc {
    static {
        xkc.h(new xkc());
    }

    public static ykc i(String str, CharSequence charSequence, int i) {
        ykc M = ykc.M(fa4.class);
        M.b = false;
        M.A = i;
        M.m = str;
        M.n = charSequence;
        return M;
    }

    @Override
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        ((ga4) view).a(ykcVar.A, ykcVar.m, ykcVar.n);
    }

    @Override
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new ga4(0, k0cVar, context);
    }
}
