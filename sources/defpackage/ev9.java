package defpackage;

import android.content.Context;
import android.view.View;
public final class ev9 extends hic {
    public static final int b = 0;

    static {
        hic.h(new hic());
    }

    @Override
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        ((gv9) view).d((wl0) iicVar.H, (dv9) iicVar.I, iicVar.s);
    }

    @Override
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        gv9 gv9Var = new gv9(context, aybVar);
        gv9Var.setBackground(new rp9(eyb.u0(eyb.X5, aybVar)));
        return gv9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
