package defpackage;

import android.content.Context;
import android.view.View;
public final class j54 extends qfc {
    public static final int b = 0;

    static {
        qfc.h(new qfc());
    }

    @Override
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        k54 k54Var = (k54) view;
        k54Var.n = (fkc) rfcVar.H;
        k54Var.r = rfcVar;
        k54Var.b(rfcVar.A, false);
    }

    @Override
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new k54(context, hvbVar);
    }
}
