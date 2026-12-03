package defpackage;

import android.content.Context;
import android.view.View;
public final class ln7 extends aec {
    public static final int b = 0;

    static {
        aec.h(new aec());
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        mn7 mn7Var = (mn7) view;
        mn7Var.a(becVar.d, becVar.A, (vdb) becVar.H);
        mn7Var.b(becVar.e, false);
        boolean z2 = becVar.f;
        if (mn7Var.h != z2) {
            mn7Var.h = z2;
            mn7Var.G.a(z2);
            mn7Var.invalidate();
        }
        mn7Var.setOnCheckboxClick(becVar.E);
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new mn7(context, rtbVar);
    }
}
