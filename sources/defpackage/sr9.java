package defpackage;

import android.content.Context;
import android.view.View;
public final class sr9 extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        ((ur9) view).d((jl0) cecVar.H, (rr9) cecVar.I, cecVar.s);
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        ur9 ur9Var = new ur9(context, stbVar);
        ur9Var.setBackground(new em9(xtb.v0(xtb.d6, stbVar)));
        return ur9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
