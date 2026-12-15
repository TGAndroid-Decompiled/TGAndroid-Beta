package defpackage;

import android.content.Context;
import android.view.View;
public final class ia4 extends hic {
    static {
        hic.h(new hic());
    }

    public static iic i(String str, CharSequence charSequence, int i) {
        iic M = iic.M(ia4.class);
        M.b = false;
        M.A = i;
        M.m = str;
        M.n = charSequence;
        return M;
    }

    @Override
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        ((ja4) view).a(iicVar.A, iicVar.m, iicVar.n);
    }

    @Override
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new ja4(0, aybVar, context);
    }
}
