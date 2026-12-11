package defpackage;

import android.content.Context;
import android.view.View;
public final class km9 extends fgc {
    public static final int b = 0;

    static {
        fgc.h(new fgc());
    }

    @Override
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        ((lm9) view).i((wl0) ggcVar.H, (wp9) ggcVar.I);
    }

    @Override
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        lm9 lm9Var = new lm9(i, ewbVar, context);
        lm9Var.setBackground(new ho9(jwb.w0(jwb.d6, ewbVar)));
        return lm9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
