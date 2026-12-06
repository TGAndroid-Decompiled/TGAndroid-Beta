package defpackage;

import android.content.Context;
import android.view.View;
public final class it9 extends xfc {
    public static final int b = 0;

    static {
        xfc.h(new xfc());
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        ((kt9) view).d((ql0) yfcVar.H, (ht9) yfcVar.I, yfcVar.s);
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        kt9 kt9Var = new kt9(context, nvbVar);
        kt9Var.setBackground(new vn9(svb.w0(svb.d6, nvbVar)));
        return kt9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
