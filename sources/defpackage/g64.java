package defpackage;

import android.content.Context;
import android.view.View;
public final class g64 extends hic {
    public static final int b = 0;

    static {
        hic.h(new hic());
    }

    @Override
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        h64 h64Var = (h64) view;
        h64Var.n = (zmc) iicVar.H;
        h64Var.r = iicVar;
        h64Var.b(iicVar.A, false);
    }

    @Override
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new h64(context, aybVar);
    }
}
