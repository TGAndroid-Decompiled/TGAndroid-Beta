package defpackage;

import android.content.Context;
import android.view.View;
public final class bl9 extends aec {
    public static final int b = 0;

    static {
        aec.h(new aec());
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        ((cl9) view).c = (jl0) becVar.H;
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new cl9(context, rtbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
