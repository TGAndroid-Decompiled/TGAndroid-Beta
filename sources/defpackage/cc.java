package defpackage;

import android.content.Context;
import android.view.View;
public final class cc extends xfc {
    static {
        xfc.h(new xfc());
    }

    public static yfc i(int i, String str, String str2) {
        yfc L = yfc.L(cc.class);
        L.k = i;
        L.m = str;
        L.n = str2;
        return L;
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        ((dc) view).a(yfcVar.k, yfcVar.m, yfcVar.n);
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new dc(nvbVar, context, false);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
