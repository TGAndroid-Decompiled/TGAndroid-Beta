package defpackage;

import android.content.Context;
import android.view.View;
public final class ni9 extends zbc {
    public static final int b = 0;

    static {
        zbc.h(new zbc());
    }

    @Override
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        ((oi9) view).i((mk0) accVar.H, (yl9) accVar.I);
    }

    @Override
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        oi9 oi9Var = new oi9(i, trbVar, context);
        oi9Var.setBackground(new kk9(xrb.v0(xrb.d6, trbVar)));
        return oi9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
