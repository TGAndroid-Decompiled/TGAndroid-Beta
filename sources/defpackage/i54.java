package defpackage;

import android.content.Context;
import android.view.View;
public final class i54 extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        j54 j54Var = (j54) view;
        j54Var.n = (qic) cecVar.H;
        j54Var.r = cecVar;
        j54Var.b(cecVar.A, false);
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new j54(context, stbVar);
    }
}
