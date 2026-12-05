package defpackage;

import android.content.Context;
import android.view.View;
public final class nl9 extends qfc {
    public static final int b = 0;

    static {
        qfc.h(new qfc());
    }

    @Override
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        ((ol9) view).h((kl0) rfcVar.H, (xo9) rfcVar.I);
    }

    @Override
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        ol9 ol9Var = new ol9(i, hvbVar, context);
        ol9Var.setBackground(new kn9(lvb.v0(lvb.d6, hvbVar)));
        return ol9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
