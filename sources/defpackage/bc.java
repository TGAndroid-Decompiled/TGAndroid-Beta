package defpackage;

import android.content.Context;
import android.view.View;
public final class bc extends hic {
    static {
        hic.h(new hic());
    }

    public static iic i(int i, int i2, CharSequence charSequence, String str) {
        iic M = iic.M(bc.class);
        M.d = i;
        M.A = i2;
        M.k = 2131231110;
        M.m = charSequence;
        M.n = str;
        return M;
    }

    @Override
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        ((cc) view).a(iicVar.A, iicVar.k, iicVar.m, iicVar.n);
    }

    @Override
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new cc(context, aybVar);
    }
}
