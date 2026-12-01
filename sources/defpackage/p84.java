package defpackage;

import android.content.Context;
import android.view.View;
public final class p84 extends gdc {
    static {
        gdc.h(new gdc());
    }

    public static hdc i(String str, CharSequence charSequence, int i) {
        hdc L = hdc.L(p84.class);
        L.b = false;
        L.A = i;
        L.m = str;
        L.n = charSequence;
        return L;
    }

    @Override
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        ((q84) view).a(hdcVar.A, hdcVar.m, hdcVar.n);
    }

    @Override
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new q84(0, atbVar, context);
    }
}
