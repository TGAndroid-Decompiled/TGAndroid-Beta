package defpackage;

import android.content.Context;
import android.view.View;
public final class aa4 extends kce {
    public static final int b = 0;

    static {
        kce.h(new kce());
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        ba4 ba4Var = (ba4) view;
        ba4Var.n = (qhe) lceVar.H;
        ba4Var.r = lceVar;
        ba4Var.b(lceVar.A, false);
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new ba4(context, krdVar);
    }
}
