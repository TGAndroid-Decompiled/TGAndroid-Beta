package defpackage;

import android.content.Context;
import android.view.View;
public final class sn9 extends hic {
    public static final int b = 0;

    static {
        hic.h(new hic());
    }

    @Override
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        ((tn9) view).h((wl0) iicVar.H, (er9) iicVar.I);
    }

    @Override
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        tn9 tn9Var = new tn9(i, aybVar, context);
        tn9Var.setBackground(new rp9(eyb.u0(eyb.X5, aybVar)));
        return tn9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
