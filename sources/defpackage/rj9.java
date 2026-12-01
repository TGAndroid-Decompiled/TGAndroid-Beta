package defpackage;

import android.content.Context;
import android.view.View;
public final class rj9 extends edc {
    public static final int b = 0;

    static {
        edc.h(new edc());
    }

    @Override
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        ((sj9) view).i((xk0) fdcVar.H, (bn9) fdcVar.I);
    }

    @Override
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        sj9 sj9Var = new sj9(i, ysbVar, context);
        sj9Var.setBackground(new nl9(ctb.v0(ctb.d6, ysbVar)));
        return sj9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
