package defpackage;

import android.content.Context;
import android.view.View;
public final class ld6 extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        ((md6) view).set((od6) cecVar.H);
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new md6(context);
    }

    @Override
    public final boolean e(cec cecVar, cec cecVar2) {
        if (cecVar.H == cecVar2.H) {
            return true;
        }
        return false;
    }
}
