package defpackage;

import android.content.Context;
import android.view.View;
public final class gn9 extends fgc {
    public static final int b = 0;

    static {
        fgc.h(new fgc());
    }

    @Override
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        hn9 hn9Var = (hn9) view;
        wl0 wl0Var = (wl0) ggcVar.H;
        hn9Var.a = wl0Var;
        hn9Var.w = (zo9) ggcVar.I;
        hn9Var.x = jh6.a0;
        hn9Var.c(wl0Var);
    }

    @Override
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new hn9(context, ewbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
