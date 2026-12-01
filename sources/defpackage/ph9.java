package defpackage;

import android.content.Context;
import android.view.View;
public final class ph9 extends gdc {
    static {
        gdc.h(new gdc());
    }

    public static hdc i(String str) {
        hdc L = hdc.L(ph9.class);
        L.m = str;
        return L;
    }

    @Override
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        ((qh9) view).set(hdcVar.m);
    }

    @Override
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new qh9(context, atbVar);
    }
}
