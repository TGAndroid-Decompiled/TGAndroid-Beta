package defpackage;

import android.content.Context;
import android.view.View;
public final class r34 extends zbc {
    public static final int b = 0;

    static {
        zbc.h(new zbc());
    }

    @Override
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        s34 s34Var = (s34) view;
        s34Var.n = (ngc) accVar.H;
        s34Var.r = accVar;
        s34Var.b(accVar.A, false);
    }

    @Override
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new s34(context, trbVar);
    }
}
