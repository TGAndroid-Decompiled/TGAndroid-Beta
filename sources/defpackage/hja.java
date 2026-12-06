package defpackage;

import android.content.Context;
import android.view.View;
public final class hja extends xfc {
    public static final int b = 0;

    static {
        xfc.h(new xfc());
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        Object obj = yfcVar.H;
        if (obj instanceof fz8) {
            fz8 fz8Var = (fz8) obj;
            ((jja) view).b(yfcVar.m, fz8Var.d, fz8Var.e, z);
        } else if (obj instanceof dh7) {
            ((jja) view).a(yfcVar.m, ((dh7) obj).b, true, z);
        }
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new jja(context);
    }
}
