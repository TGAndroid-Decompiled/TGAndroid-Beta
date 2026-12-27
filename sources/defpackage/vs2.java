package defpackage;

import android.content.Context;
import android.view.View;
public final class vs2 extends kce {
    public static final int b = 0;

    static {
        kce.h(new kce());
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        long j = lceVar.C;
        ((ws2) view).a((int) j, (int) (j >>> 32), lceVar.k, lceVar.m, lceVar.o, lceVar.r);
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new ws2(krdVar, context, false);
    }
}
