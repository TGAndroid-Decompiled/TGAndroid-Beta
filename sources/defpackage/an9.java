package defpackage;

import android.content.Context;
import android.view.View;
public final class an9 extends rgc {
    public static final int b = 0;

    static {
        rgc.h(new rgc());
    }

    @Override
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        bn9 bn9Var = (bn9) view;
        vl0 vl0Var = (vl0) sgcVar.H;
        bn9Var.a = vl0Var;
        bn9Var.F = (zm9) sgcVar.I;
        bn9Var.c(vl0Var);
        bn9Var.i();
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        bn9 bn9Var = new bn9(i, iwbVar, context);
        bn9Var.setBackground(new po9(nwb.w0(nwb.d6, iwbVar)));
        return bn9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
