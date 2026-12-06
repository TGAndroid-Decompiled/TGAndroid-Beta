package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
public final class nc9 extends xfc {
    public static final int b = 0;

    static {
        xfc.h(new xfc());
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        ta7 ta7Var = (ta7) view;
        ta7Var.a((TLObject) yfcVar.H, yfcVar.A, true);
        ta7Var.setOnClickListener(yfcVar.E);
    }

    @Override
    public final boolean c(yfc yfcVar, yfc yfcVar2) {
        if (yfcVar.C == yfcVar2.C) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        ta7 ta7Var = new ta7(context);
        ta7Var.setBackground(svb.M0(false));
        return ta7Var;
    }

    @Override
    public final boolean e(yfc yfcVar, yfc yfcVar2) {
        if (yfcVar.C == yfcVar2.C) {
            return true;
        }
        return false;
    }
}
