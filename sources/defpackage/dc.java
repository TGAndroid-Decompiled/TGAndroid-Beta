package defpackage;

import android.content.Context;
import android.view.View;
public final class dc extends kce {
    static {
        kce.h(new kce());
    }

    public static lce i(int i, String str, String str2) {
        lce M = lce.M(dc.class);
        M.k = i;
        M.m = str;
        M.n = str2;
        return M;
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        ((ec) view).a(lceVar.k, lceVar.m, lceVar.n);
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new ec(krdVar, context, false);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
