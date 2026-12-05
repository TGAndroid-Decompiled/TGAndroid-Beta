package defpackage;

import android.content.Context;
import android.view.View;
public final class km9 extends qfc {
    public static final int b = 0;

    static {
        qfc.h(new qfc());
    }

    @Override
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        lm9 lm9Var = (lm9) view;
        kl0 kl0Var = (kl0) rfcVar.H;
        lm9Var.a = kl0Var;
        lm9Var.w = (co9) rfcVar.I;
        lm9Var.x = ag6.a0;
        lm9Var.c(kl0Var);
    }

    @Override
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new lm9(context, hvbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
