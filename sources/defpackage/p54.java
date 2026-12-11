package defpackage;

import android.content.Context;
import android.view.View;
public final class p54 extends fgc {
    public static final int b = 0;

    static {
        fgc.h(new fgc());
    }

    @Override
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        q54 q54Var = (q54) view;
        q54Var.n = (xkc) ggcVar.H;
        q54Var.r = ggcVar;
        q54Var.b(ggcVar.A, false);
    }

    @Override
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new q54(context, ewbVar);
    }
}
