package defpackage;

import android.content.Context;
import android.view.View;
public final class bx9 extends xkc {
    public static final int b = 0;

    static {
        xkc.h(new xkc());
    }

    @Override
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        ((dx9) view).d((vl0) ykcVar.H, (ax9) ykcVar.I, ykcVar.s);
    }

    @Override
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        dx9 dx9Var = new dx9(context, k0cVar);
        dx9Var.setBackground(new pr9(p0c.u0(p0c.X5, k0cVar)));
        return dx9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
