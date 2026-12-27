package defpackage;

import android.content.Context;
import android.view.View;
public final class b52 extends kce {
    static {
        kce.h(new kce());
    }

    public static lce i(CharSequence charSequence, String str) {
        lce M = lce.M(b52.class);
        M.m = str;
        M.n = charSequence;
        return M;
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        c52 c52Var = (c52) view;
        CharSequence charSequence = lceVar.m;
        CharSequence charSequence2 = lceVar.n;
        c52Var.b.setText(charSequence);
        c52Var.c.setText(charSequence2);
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new c52(context, krdVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
