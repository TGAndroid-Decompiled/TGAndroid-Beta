package defpackage;

import android.content.Context;
import android.view.View;
public final class pk9 extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        qk9 qk9Var = (qk9) view;
        kl0 kl0Var = (kl0) cecVar.H;
        qk9Var.a = kl0Var;
        qk9Var.F = (ok9) cecVar.I;
        qk9Var.c(kl0Var);
        qk9Var.i();
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        qk9 qk9Var = new qk9(i, stbVar, context);
        qk9Var.setBackground(new em9(wtb.v0(wtb.d6, stbVar)));
        return qk9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
