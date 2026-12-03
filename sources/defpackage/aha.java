package defpackage;

import android.content.Context;
import android.view.View;
public final class aha extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        ((bha) view).set(cecVar.A);
    }

    @Override
    public final boolean c(cec cecVar, cec cecVar2) {
        if (cecVar.A == cecVar2.A) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new bha(context, stbVar);
    }

    @Override
    public final boolean e(cec cecVar, cec cecVar2) {
        if (cecVar.d == cecVar2.d) {
            return true;
        }
        return false;
    }
}
