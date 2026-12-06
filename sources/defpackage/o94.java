package defpackage;

import android.content.Context;
import android.view.View;
public final class o94 extends xfc {
    static {
        xfc.h(new xfc());
    }

    public static yfc i(String str, CharSequence charSequence, int i) {
        yfc L = yfc.L(o94.class);
        L.b = false;
        L.A = i;
        L.m = str;
        L.n = charSequence;
        return L;
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        ((p94) view).a(yfcVar.A, yfcVar.m, yfcVar.n);
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new p94(0, nvbVar, context);
    }
}
