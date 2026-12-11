package defpackage;

import android.content.Context;
import android.view.View;
public final class rm9 extends fgc {
    public static final int b = 0;

    static {
        fgc.h(new fgc());
    }

    @Override
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        sm9 sm9Var = (sm9) view;
        wl0 wl0Var = (wl0) ggcVar.H;
        sm9Var.a = wl0Var;
        sm9Var.F = (qm9) ggcVar.I;
        sm9Var.c(wl0Var);
        sm9Var.i();
    }

    @Override
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        sm9 sm9Var = new sm9(i, ewbVar, context);
        sm9Var.setBackground(new ho9(jwb.w0(jwb.d6, ewbVar)));
        return sm9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
