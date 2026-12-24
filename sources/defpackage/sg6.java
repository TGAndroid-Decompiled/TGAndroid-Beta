package defpackage;

import android.content.Context;
import android.view.View;
public final class sg6 extends xkc {
    public static final int b = 0;

    static {
        xkc.h(new xkc());
    }

    @Override
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        ((tg6) view).set((vg6) ykcVar.H);
    }

    @Override
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new tg6(context);
    }

    @Override
    public final boolean e(ykc ykcVar, ykc ykcVar2) {
        if (ykcVar.H == ykcVar2.H) {
            return true;
        }
        return false;
    }
}
