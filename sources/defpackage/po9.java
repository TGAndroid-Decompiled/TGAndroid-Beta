package defpackage;

import android.content.Context;
import android.view.View;
public final class po9 extends hic {
    public static final int b = 0;

    static {
        hic.h(new hic());
    }

    @Override
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        qo9 qo9Var = (qo9) view;
        wl0 wl0Var = (wl0) iicVar.H;
        qo9Var.a = wl0Var;
        qo9Var.w = (kq9) iicVar.I;
        qo9Var.x = ii6.a0;
        qo9Var.c(wl0Var);
    }

    @Override
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new qo9(context, aybVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
