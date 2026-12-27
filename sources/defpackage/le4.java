package defpackage;

import android.content.Context;
import android.view.View;
public final class le4 extends kce {
    static {
        kce.h(new kce());
    }

    public static lce i(String str, CharSequence charSequence, int i) {
        lce M = lce.M(le4.class);
        M.b = false;
        M.A = i;
        M.m = str;
        M.n = charSequence;
        return M;
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        ((me4) view).a(lceVar.A, lceVar.m, lceVar.n);
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new me4(0, krdVar, context);
    }
}
