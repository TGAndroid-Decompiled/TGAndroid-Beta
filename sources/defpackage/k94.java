package defpackage;

import android.content.Context;
import android.view.View;
public final class k94 extends qfc {
    static {
        qfc.h(new qfc());
    }

    public static rfc i(String str, CharSequence charSequence, int i) {
        rfc L = rfc.L(k94.class);
        L.b = false;
        L.A = i;
        L.m = str;
        L.n = charSequence;
        return L;
    }

    @Override
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        ((l94) view).a(rfcVar.A, rfcVar.m, rfcVar.n);
    }

    @Override
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new l94(0, hvbVar, context);
    }
}
