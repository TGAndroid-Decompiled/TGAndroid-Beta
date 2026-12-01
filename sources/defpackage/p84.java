package defpackage;

import android.content.Context;
import android.view.View;
public final class p84 extends bdc {
    static {
        bdc.h(new bdc());
    }

    public static cdc i(String str, CharSequence charSequence, int i) {
        cdc K = cdc.K(p84.class);
        K.b = false;
        K.A = i;
        K.m = str;
        K.n = charSequence;
        return K;
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        ((q84) view).a(cdcVar.A, cdcVar.m, cdcVar.n);
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        return new q84(0, vsbVar, context);
    }
}
