package defpackage;

import android.content.Context;
import android.view.View;
public final class hk9 extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        ((ik9) view).i((jl0) cecVar.H, (sn9) cecVar.I);
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        ik9 ik9Var = new ik9(i, stbVar, context);
        ik9Var.setBackground(new em9(xtb.v0(xtb.d6, stbVar)));
        return ik9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
