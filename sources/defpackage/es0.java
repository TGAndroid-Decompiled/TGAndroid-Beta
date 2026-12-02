package defpackage;

import android.content.Context;
import android.view.View;
public final class es0 extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        fs0 fs0Var = (fs0) view;
        sac sacVar = (sac) cecVar.H;
        fs0Var.a.setText(sacVar.b);
        fs0Var.b.setText(sacVar.c);
        if (fs0Var.c != z) {
            fs0Var.invalidate();
        }
        fs0Var.c = z;
        fs0Var.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new fs0(context);
    }
}
