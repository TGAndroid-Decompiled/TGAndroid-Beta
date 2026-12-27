package defpackage;

import android.content.Context;
import android.view.View;
public final class dua extends kce {
    public static final int b = 0;

    static {
        kce.h(new kce());
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        ((eua) view).set(lceVar.A);
    }

    @Override
    public final boolean c(lce lceVar, lce lceVar2) {
        if (lceVar.A == lceVar2.A) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new eua(context, krdVar);
    }

    @Override
    public final boolean e(lce lceVar, lce lceVar2) {
        if (lceVar.d == lceVar2.d) {
            return true;
        }
        return false;
    }
}
