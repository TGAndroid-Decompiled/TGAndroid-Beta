package defpackage;

import android.content.Context;
import android.view.View;
public final class el9 extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        fl9 fl9Var = (fl9) view;
        kl0 kl0Var = (kl0) cecVar.H;
        fl9Var.a = kl0Var;
        fl9Var.w = (wm9) cecVar.I;
        fl9Var.x = qf6.a0;
        fl9Var.c(kl0Var);
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new fl9(context, stbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
