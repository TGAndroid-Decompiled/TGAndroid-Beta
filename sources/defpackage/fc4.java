package defpackage;

import android.content.Context;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;
public final class fc4 extends xfc {
    public static final int b = 0;

    static {
        xfc.h(new xfc());
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        ic4 ic4Var;
        mc4 mc4Var = (mc4) view;
        mc4Var.b0 = z;
        if (mhcVar instanceof ic4) {
            ic4Var = (ic4) mhcVar;
        } else {
            ic4Var = null;
        }
        mc4Var.setHost(ic4Var);
        if (mc4Var.J0 != 0.0f) {
            mc4Var.J0 = 0.0f;
            mc4Var.invalidate();
        }
        mc4Var.setScrimHidden(false);
        mc4Var.x((k97) yfcVar.H, (ArrayList) yfcVar.I);
        mc4Var.invalidate();
    }

    @Override
    public final boolean c(yfc yfcVar, yfc yfcVar2) {
        if (yfcVar.H == yfcVar2.H && Objects.equals(yfcVar.I, yfcVar2.I) && yfcVar.j == yfcVar2.j) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new mc4(i, nvbVar, context);
    }

    @Override
    public final boolean e(yfc yfcVar, yfc yfcVar2) {
        if (yfcVar.d == yfcVar2.d && yfcVar.C == yfcVar2.C) {
            return true;
        }
        return false;
    }
}
