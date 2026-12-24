package defpackage;

import android.content.Context;
import android.view.View;
public final class ao2 extends xkc {
    public static final int b = 0;

    static {
        xkc.h(new xkc());
    }

    @Override
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        view.requestLayout();
    }

    @Override
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        bo2 bo2Var = new bo2(context, k0cVar, (byte) 0);
        bo2Var.setIsSingleCell(true);
        bo2Var.setViewType(35);
        return bo2Var;
    }

    @Override
    public final boolean e(ykc ykcVar, ykc ykcVar2) {
        if (ykcVar.d == ykcVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
