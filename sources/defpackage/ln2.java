package defpackage;

import android.content.Context;
import android.view.View;
public final class ln2 extends xfc {
    public static final int b = 0;

    static {
        xfc.h(new xfc());
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        view.requestLayout();
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        mn2 mn2Var = new mn2(context, nvbVar, (byte) 0);
        mn2Var.setIsSingleCell(true);
        mn2Var.setViewType(35);
        return mn2Var;
    }

    @Override
    public final boolean e(yfc yfcVar, yfc yfcVar2) {
        if (yfcVar.d == yfcVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
