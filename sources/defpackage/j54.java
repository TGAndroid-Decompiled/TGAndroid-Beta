package defpackage;

import android.content.Context;
import android.view.View;
public final class j54 extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        k54 k54Var = (k54) view;
        k54Var.n = (qic) cecVar.H;
        k54Var.r = cecVar;
        k54Var.b(cecVar.A, false);
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new k54(context, stbVar);
    }
}
