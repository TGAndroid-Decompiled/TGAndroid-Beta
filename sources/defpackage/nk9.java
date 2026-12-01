package defpackage;

import android.content.Context;
import android.view.View;
public final class nk9 extends edc {
    public static final int b = 0;

    static {
        edc.h(new edc());
    }

    @Override
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        ok9 ok9Var = (ok9) view;
        xk0 xk0Var = (xk0) fdcVar.H;
        ok9Var.a = xk0Var;
        ok9Var.w = (fm9) fdcVar.I;
        ok9Var.x = ve6.a0;
        ok9Var.c(xk0Var);
    }

    @Override
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new ok9(context, ysbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
