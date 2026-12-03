package defpackage;

import android.content.Context;
import android.view.View;
public final class i54 extends aec {
    public static final int b = 0;

    static {
        aec.h(new aec());
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        j54 j54Var = (j54) view;
        j54Var.n = (pic) becVar.H;
        j54Var.r = becVar;
        j54Var.b(becVar.A, false);
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new j54(context, rtbVar);
    }
}
