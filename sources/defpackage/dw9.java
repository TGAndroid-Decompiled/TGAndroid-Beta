package defpackage;

import android.content.Context;
import android.view.View;
public final class dw9 extends kce {
    public static final int b = 0;

    static {
        kce.h(new kce());
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        ((ew9) view).j((jn0) lceVar.H, (oz9) lceVar.I);
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        ew9 ew9Var = new ew9(i, krdVar, context);
        ew9Var.setBackground(new by9(ord.u0(ord.X5, krdVar)));
        return ew9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
