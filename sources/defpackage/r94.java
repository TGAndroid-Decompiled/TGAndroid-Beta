package defpackage;

import android.content.Context;
import android.view.View;
public final class r94 extends fgc {
    static {
        fgc.h(new fgc());
    }

    public static ggc i(String str, CharSequence charSequence, int i) {
        ggc L = ggc.L(r94.class);
        L.b = false;
        L.A = i;
        L.m = str;
        L.n = charSequence;
        return L;
    }

    @Override
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        ((s94) view).a(ggcVar.A, ggcVar.m, ggcVar.n);
    }

    @Override
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new s94(0, ewbVar, context);
    }
}
