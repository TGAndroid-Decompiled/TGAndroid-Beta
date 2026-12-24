package defpackage;

import android.content.Context;
import android.view.View;
public final class dc extends xkc {
    static {
        xkc.h(new xkc());
    }

    public static ykc i(int i, String str, String str2) {
        ykc M = ykc.M(dc.class);
        M.k = i;
        M.m = str;
        M.n = str2;
        return M;
    }

    @Override
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        ((ec) view).a(ykcVar.k, ykcVar.m, ykcVar.n);
    }

    @Override
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new ec(k0cVar, context, false);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
