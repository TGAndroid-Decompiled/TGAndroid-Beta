package defpackage;

import android.content.Context;
import android.view.View;
public final class mm6 extends kce {
    public static final int b = 0;

    static {
        kce.h(new kce());
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        ((nm6) view).set((pm6) lceVar.H);
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new nm6(context);
    }

    @Override
    public final boolean e(lce lceVar, lce lceVar2) {
        if (lceVar.H == lceVar2.H) {
            return true;
        }
        return false;
    }
}
