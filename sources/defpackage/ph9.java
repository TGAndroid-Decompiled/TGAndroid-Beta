package defpackage;

import android.content.Context;
import android.view.View;
public final class ph9 extends edc {
    static {
        edc.h(new edc());
    }

    public static fdc i(String str) {
        fdc L = fdc.L(ph9.class);
        L.m = str;
        return L;
    }

    @Override
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        ((qh9) view).set(fdcVar.m);
    }

    @Override
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new qh9(context, ysbVar);
    }
}
