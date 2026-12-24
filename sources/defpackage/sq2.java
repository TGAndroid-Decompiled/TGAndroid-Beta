package defpackage;

import android.content.Context;
import android.view.View;
public final class sq2 extends xkc {
    public static final int b = 0;

    static {
        xkc.h(new xkc());
    }

    @Override
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        long j = ykcVar.C;
        ((tq2) view).a((int) j, (int) (j >>> 32), ykcVar.k, ykcVar.m, ykcVar.o, ykcVar.r);
    }

    @Override
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new tq2(k0cVar, context, false);
    }
}
