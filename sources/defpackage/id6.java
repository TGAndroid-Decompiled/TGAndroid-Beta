package defpackage;

import android.content.Context;
import android.view.View;
public final class id6 extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        ((jd6) view).set((od6) cecVar.H);
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        jd6 jd6Var = new jd6(i, context, false);
        jd6Var.setLayoutParams(new bd9(-2, -2));
        return jd6Var;
    }

    @Override
    public final boolean e(cec cecVar, cec cecVar2) {
        if (cecVar.H == cecVar2.H) {
            return true;
        }
        return false;
    }
}
