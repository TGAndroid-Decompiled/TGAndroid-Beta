package defpackage;

import android.content.Context;
import android.view.View;
public final class cl9 extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        ((dl9) view).c = (jl0) cecVar.H;
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new dl9(context, stbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
