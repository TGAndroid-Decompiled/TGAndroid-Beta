package defpackage;

import android.content.Context;
import android.view.View;
public final class fi9 extends bec {
    static {
        bec.h(new bec());
    }

    public static cec i(String str) {
        cec L = cec.L(fi9.class);
        L.m = str;
        return L;
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        ((gi9) view).set(cecVar.m);
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new gi9(context, stbVar);
    }
}
