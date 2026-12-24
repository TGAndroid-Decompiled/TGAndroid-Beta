package defpackage;

import android.content.Context;
import android.view.View;
public final class og6 extends xkc {
    public static final int b = 0;

    static {
        xkc.h(new xkc());
    }

    @Override
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        ((pg6) view).set((ug6) ykcVar.H);
    }

    @Override
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        pg6 pg6Var = new pg6(i, context, false);
        pg6Var.setLayoutParams(new oi9(-2, -2));
        return pg6Var;
    }

    @Override
    public final boolean e(ykc ykcVar, ykc ykcVar2) {
        if (ykcVar.H == ykcVar2.H) {
            return true;
        }
        return false;
    }
}
