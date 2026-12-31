package defpackage;

import android.content.Context;
import android.view.View;
public final class bc extends zef {
    static {
        zef.h(new zef());
    }

    public static aff i(int i, int i2, CharSequence charSequence, String str) {
        aff M = aff.M(bc.class);
        M.d = i;
        M.A = i2;
        M.k = 2131231111;
        M.m = charSequence;
        M.n = str;
        return M;
    }

    @Override
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        ((cc) view).a(affVar.A, affVar.k, affVar.m, affVar.n);
    }

    @Override
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new cc(context, wueVar);
    }
}
