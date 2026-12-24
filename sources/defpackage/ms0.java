package defpackage;

import android.content.Context;
import android.view.View;
public final class ms0 extends xkc {
    public static final int b = 0;

    static {
        xkc.h(new xkc());
    }

    @Override
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        ns0 ns0Var = (ns0) view;
        shc shcVar = (shc) ykcVar.H;
        ns0Var.a.setText(shcVar.b);
        ns0Var.b.setText(shcVar.c);
        if (ns0Var.c != z) {
            ns0Var.invalidate();
        }
        ns0Var.c = z;
        ns0Var.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new ns0(context);
    }
}
