package defpackage;

import android.content.Context;
import android.view.View;
public final class in2 extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        view.requestLayout();
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        jn2 jn2Var = new jn2(context, stbVar, (byte) 0);
        jn2Var.setIsSingleCell(true);
        jn2Var.setViewType(35);
        return jn2Var;
    }

    @Override
    public final boolean e(cec cecVar, cec cecVar2) {
        if (cecVar.d == cecVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
