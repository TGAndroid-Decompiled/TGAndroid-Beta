package defpackage;

import android.content.Context;
import android.view.View;
public final class o44 extends edc {
    public static final int b = 0;

    static {
        edc.h(new edc());
    }

    @Override
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        p44 p44Var = (p44) view;
        p44Var.n = (shc) fdcVar.H;
        p44Var.r = fdcVar;
        p44Var.b(fdcVar.A, false);
    }

    @Override
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new p44(context, ysbVar);
    }
}
