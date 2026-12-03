package defpackage;

import android.content.Context;
import android.view.View;
public final class fs0 extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        gs0 gs0Var = (gs0) view;
        sac sacVar = (sac) cecVar.H;
        gs0Var.a.setText(sacVar.b);
        gs0Var.b.setText(sacVar.c);
        if (gs0Var.c != z) {
            gs0Var.invalidate();
        }
        gs0Var.c = z;
        gs0Var.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new gs0(context);
    }
}
