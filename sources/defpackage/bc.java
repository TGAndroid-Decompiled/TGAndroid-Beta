package defpackage;

import android.content.Context;
import android.view.View;
public final class bc extends kce {
    static {
        kce.h(new kce());
    }

    public static lce i(int i, int i2, CharSequence charSequence, String str) {
        lce M = lce.M(bc.class);
        M.d = i;
        M.A = i2;
        M.k = 2131231111;
        M.m = charSequence;
        M.n = str;
        return M;
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        ((cc) view).a(lceVar.A, lceVar.k, lceVar.m, lceVar.n);
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new cc(context, krdVar);
    }
}
