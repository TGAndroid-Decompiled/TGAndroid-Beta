package defpackage;

import android.content.Context;
import android.view.View;
public final class kfb extends xfc {
    public static final int c = 0;
    public ss2 b;

    static {
        xfc.h(new xfc());
    }

    @Override
    public final void a(ce9 ce9Var, View view, yfc yfcVar) {
        boolean z;
        sqa sqaVar = (sqa) view;
        if (yfcVar != null && yfcVar.h) {
            z = true;
        } else {
            z = false;
        }
        sqaVar.l(z, false);
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        sqa sqaVar = (sqa) view;
        sqaVar.k(yfcVar.w, (k97) yfcVar.H, false);
        sqaVar.i(yfcVar.e, false);
        sqaVar.l(yfcVar.h, false);
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        if (this.b == null) {
            this.b = new ss2(context, nvbVar);
        }
        sqa sqaVar = new sqa(context, this.b, i);
        sqaVar.x0 = true;
        sqaVar.e0 = true;
        return sqaVar;
    }

    @Override
    public final boolean e(yfc yfcVar, yfc yfcVar2) {
        if (yfcVar.r == yfcVar2.r && yfcVar.e == yfcVar2.e && yfcVar.C == yfcVar2.C) {
            return true;
        }
        return false;
    }
}
