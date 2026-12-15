package defpackage;

import android.content.Context;
import android.view.View;
public final class bc extends fic {
    static {
        fic.h(new fic());
    }

    public static gic i(int i, int i2, CharSequence charSequence, String str) {
        gic M = gic.M(bc.class);
        M.d = i;
        M.A = i2;
        M.k = 2131231110;
        M.m = charSequence;
        M.n = str;
        return M;
    }

    @Override
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        ((cc) view).a(gicVar.A, gicVar.k, gicVar.m, gicVar.n);
    }

    @Override
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new cc(context, yxbVar);
    }
}
