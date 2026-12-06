package defpackage;

import android.content.Context;
import android.view.View;
public final class ac extends xfc {
    static {
        xfc.h(new xfc());
    }

    public static yfc i(int i, int i2, CharSequence charSequence, String str) {
        yfc L = yfc.L(ac.class);
        L.d = i;
        L.A = i2;
        L.k = 2131231110;
        L.m = charSequence;
        L.n = str;
        return L;
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        ((bc) view).a(yfcVar.A, yfcVar.k, yfcVar.m, yfcVar.n);
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new bc(context, nvbVar);
    }
}
