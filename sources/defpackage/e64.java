package defpackage;

import android.content.Context;
import android.view.View;
public final class e64 extends xkc {
    public static final int b = 0;

    static {
        xkc.h(new xkc());
    }

    @Override
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        f64 f64Var = (f64) view;
        f64Var.n = (cqc) ykcVar.H;
        f64Var.r = ykcVar;
        f64Var.b(ykcVar.A, false);
    }

    @Override
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new f64(context, k0cVar);
    }
}
