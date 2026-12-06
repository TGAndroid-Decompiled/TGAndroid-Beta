package defpackage;

import android.content.Context;
import android.view.View;
public final class n54 extends xfc {
    public static final int b = 0;

    static {
        xfc.h(new xfc());
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        o54 o54Var = (o54) view;
        o54Var.n = (mkc) yfcVar.H;
        o54Var.r = yfcVar;
        o54Var.b(yfcVar.A, false);
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new o54(context, nvbVar);
    }
}
