package defpackage;

import android.content.Context;
import android.view.View;
public final class ac extends fgc {
    static {
        fgc.h(new fgc());
    }

    public static ggc i(int i, int i2, CharSequence charSequence, String str) {
        ggc L = ggc.L(ac.class);
        L.d = i;
        L.A = i2;
        L.k = 2131231110;
        L.m = charSequence;
        L.n = str;
        return L;
    }

    @Override
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        ((bc) view).a(ggcVar.A, ggcVar.k, ggcVar.m, ggcVar.n);
    }

    @Override
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new bc(context, ewbVar);
    }
}
