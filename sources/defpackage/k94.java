package defpackage;

import android.content.Context;
import android.view.View;
public final class k94 extends bec {
    static {
        bec.h(new bec());
    }

    public static cec i(String str, CharSequence charSequence, int i) {
        cec L = cec.L(k94.class);
        L.b = false;
        L.A = i;
        L.m = str;
        L.n = charSequence;
        return L;
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        ((l94) view).a(cecVar.A, cecVar.m, cecVar.n);
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new l94(0, stbVar, context);
    }
}
