package defpackage;

import android.content.Context;
import android.view.View;
public final class br9 extends edc {
    public static final int b = 0;

    static {
        edc.h(new edc());
    }

    @Override
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        ((dr9) view).d((xk0) fdcVar.H, (ar9) fdcVar.I, fdcVar.s);
    }

    @Override
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        dr9 dr9Var = new dr9(context, ysbVar);
        dr9Var.setBackground(new nl9(ctb.v0(ctb.d6, ysbVar)));
        return dr9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
