package defpackage;

import android.content.Context;
import android.view.View;
public final class tm9 extends xfc {
    public static final int b = 0;

    static {
        xfc.h(new xfc());
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        ((um9) view).c = (ql0) yfcVar.H;
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new um9(context, nvbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
