package defpackage;

import android.content.Context;
import android.view.View;
public final class ac extends bec {
    static {
        bec.h(new bec());
    }

    public static cec i(int i, String str, String str2) {
        cec L = cec.L(ac.class);
        L.k = i;
        L.m = str;
        L.n = str2;
        return L;
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        ((bc) view).a(cecVar.k, cecVar.m, cecVar.n);
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new bc(stbVar, context, false);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
