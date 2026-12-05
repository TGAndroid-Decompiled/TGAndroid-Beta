package defpackage;

import android.content.Context;
import android.view.View;
public final class ac extends qfc {
    static {
        qfc.h(new qfc());
    }

    public static rfc i(int i, String str, String str2) {
        rfc L = rfc.L(ac.class);
        L.k = i;
        L.m = str;
        L.n = str2;
        return L;
    }

    @Override
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        ((bc) view).a(rfcVar.k, rfcVar.m, rfcVar.n);
    }

    @Override
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new bc(hvbVar, context, false);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
