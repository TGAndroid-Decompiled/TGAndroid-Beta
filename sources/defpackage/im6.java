package defpackage;

import android.content.Context;
import android.view.View;
public final class im6 extends kce {
    public static final int b = 0;

    static {
        kce.h(new kce());
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        ((jm6) view).set((om6) lceVar.H);
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        jm6 jm6Var = new jm6(i, context, false);
        jm6Var.setLayoutParams(new bp9(-2, -2));
        return jm6Var;
    }

    @Override
    public final boolean e(lce lceVar, lce lceVar2) {
        if (lceVar.H == lceVar2.H) {
            return true;
        }
        return false;
    }
}
