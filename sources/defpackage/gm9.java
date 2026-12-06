package defpackage;

import android.content.Context;
import android.view.View;
public final class gm9 extends xfc {
    public static final int b = 0;

    static {
        xfc.h(new xfc());
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        hm9 hm9Var = (hm9) view;
        ql0 ql0Var = (ql0) yfcVar.H;
        hm9Var.a = ql0Var;
        hm9Var.F = (fm9) yfcVar.I;
        hm9Var.c(ql0Var);
        hm9Var.i();
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        hm9 hm9Var = new hm9(i, nvbVar, context);
        hm9Var.setBackground(new vn9(svb.w0(svb.d6, nvbVar)));
        return hm9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
