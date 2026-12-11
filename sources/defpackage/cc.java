package defpackage;

import android.content.Context;
import android.view.View;
public final class cc extends fgc {
    static {
        fgc.h(new fgc());
    }

    public static ggc i(int i, String str, String str2) {
        ggc L = ggc.L(cc.class);
        L.k = i;
        L.m = str;
        L.n = str2;
        return L;
    }

    @Override
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        ((dc) view).a(ggcVar.k, ggcVar.m, ggcVar.n);
    }

    @Override
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new dc(ewbVar, context, false);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
