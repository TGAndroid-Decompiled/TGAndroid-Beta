package defpackage;

import android.content.Context;
import android.view.View;
public final class be6 extends xfc {
    public static final int b = 0;

    static {
        xfc.h(new xfc());
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        ((ce6) view).set((ee6) yfcVar.H);
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new ce6(context);
    }

    @Override
    public final boolean e(yfc yfcVar, yfc yfcVar2) {
        if (yfcVar.H == yfcVar2.H) {
            return true;
        }
        return false;
    }
}
