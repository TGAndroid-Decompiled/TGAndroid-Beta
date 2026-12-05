package defpackage;

import android.content.Context;
import android.view.View;
public final class vl9 extends qfc {
    public static final int b = 0;

    static {
        qfc.h(new qfc());
    }

    @Override
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        wl9 wl9Var = (wl9) view;
        kl0 kl0Var = (kl0) rfcVar.H;
        wl9Var.a = kl0Var;
        wl9Var.F = (ul9) rfcVar.I;
        wl9Var.c(kl0Var);
        wl9Var.h();
    }

    @Override
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        wl9 wl9Var = new wl9(i, hvbVar, context);
        wl9Var.setBackground(new kn9(lvb.v0(lvb.d6, hvbVar)));
        return wl9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
