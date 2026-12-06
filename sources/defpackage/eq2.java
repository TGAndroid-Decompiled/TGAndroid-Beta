package defpackage;

import android.content.Context;
import android.view.View;
public final class eq2 extends xfc {
    public static final int b = 0;

    static {
        xfc.h(new xfc());
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        long j = yfcVar.C;
        ((fq2) view).a((int) j, (int) (j >>> 32), yfcVar.k, yfcVar.m, yfcVar.o, yfcVar.r);
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new fq2(nvbVar, context, false);
    }
}
