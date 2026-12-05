package defpackage;

import android.content.Context;
import android.view.View;
public final class lj9 extends qfc {
    static {
        qfc.h(new qfc());
    }

    public static rfc i(String str) {
        rfc L = rfc.L(lj9.class);
        L.m = str;
        return L;
    }

    @Override
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        ((mj9) view).set(rfcVar.m);
    }

    @Override
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new mj9(context, hvbVar);
    }
}
