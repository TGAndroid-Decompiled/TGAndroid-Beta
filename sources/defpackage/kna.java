package defpackage;

import android.content.Context;
import android.view.View;
public final class kna extends xkc {
    public static final int b = 0;

    static {
        xkc.h(new xkc());
    }

    @Override
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        Object obj = ykcVar.H;
        if (obj instanceof x29) {
            x29 x29Var = (x29) obj;
            ((mna) view).b(ykcVar.m, x29Var.d, x29Var.e, z);
        } else if (obj instanceof ck7) {
            ((mna) view).a(ykcVar.m, ((ck7) obj).b, true, z);
        }
    }

    @Override
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new mna(context);
    }
}
