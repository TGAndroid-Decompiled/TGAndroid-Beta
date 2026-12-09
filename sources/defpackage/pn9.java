package defpackage;

import android.content.Context;
import android.view.View;
public final class pn9 extends rgc {
    public static final int b = 0;

    static {
        rgc.h(new rgc());
    }

    @Override
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        qn9 qn9Var = (qn9) view;
        vl0 vl0Var = (vl0) sgcVar.H;
        qn9Var.a = vl0Var;
        qn9Var.w = (hp9) sgcVar.I;
        qn9Var.x = kh6.a0;
        qn9Var.c(vl0Var);
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new qn9(context, iwbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
