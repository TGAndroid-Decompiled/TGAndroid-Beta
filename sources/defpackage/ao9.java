package defpackage;

import android.content.Context;
import android.view.View;
public final class ao9 extends hic {
    public static final int b = 0;

    static {
        hic.h(new hic());
    }

    @Override
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        bo9 bo9Var = (bo9) view;
        wl0 wl0Var = (wl0) iicVar.H;
        bo9Var.a = wl0Var;
        bo9Var.F = (zn9) iicVar.I;
        bo9Var.c(wl0Var);
        bo9Var.h();
    }

    @Override
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        bo9 bo9Var = new bo9(i, aybVar, context);
        bo9Var.setBackground(new rp9(eyb.u0(eyb.X5, aybVar)));
        return bo9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
