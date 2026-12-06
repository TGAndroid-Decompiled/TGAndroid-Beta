package defpackage;

import android.content.Context;
import android.view.View;
public final class vm9 extends xfc {
    public static final int b = 0;

    static {
        xfc.h(new xfc());
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        wm9 wm9Var = (wm9) view;
        ql0 ql0Var = (ql0) yfcVar.H;
        wm9Var.a = ql0Var;
        wm9Var.w = (no9) yfcVar.I;
        wm9Var.x = fg6.a0;
        wm9Var.c(ql0Var);
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new wm9(context, nvbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
