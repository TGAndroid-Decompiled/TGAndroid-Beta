package defpackage;

import android.content.Context;
import android.view.View;
public final class bma extends xfc {
    public static final int b = 0;

    static {
        xfc.h(new xfc());
    }

    public static yfc i(ts6 ts6Var, nkc nkcVar) {
        yfc L = yfc.L(bma.class);
        L.H = ts6Var;
        L.I = nkcVar;
        return L;
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        cma cmaVar = (cma) view;
        Object obj = yfcVar.H;
        if (obj instanceof k97) {
            cmaVar.f((k97) obj, z);
        } else if (obj instanceof ts6) {
            ts6 ts6Var = (ts6) obj;
            cmaVar.setTag(ts6Var);
            cmaVar.f(ts6Var.e, z);
        }
        Object obj2 = yfcVar.I;
        if (obj2 instanceof nkc) {
            cmaVar.setNeedPlayMessageListener((nkc) obj2);
        }
        cmaVar.e(yfcVar.e, false);
    }

    @Override
    public final boolean c(yfc yfcVar, yfc yfcVar2) {
        if (yfcVar.d == yfcVar2.d && yfcVar.H == yfcVar2.H) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        cma cmaVar = new cma(0, nvbVar, context);
        cmaVar.setCheckForButtonPress(true);
        return cmaVar;
    }

    @Override
    public final boolean e(yfc yfcVar, yfc yfcVar2) {
        if (yfcVar.d == yfcVar2.d && yfcVar.H == yfcVar2.H) {
            return true;
        }
        return false;
    }
}
