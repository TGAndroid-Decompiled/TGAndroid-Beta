package defpackage;

import android.content.Context;
import android.view.View;
public final class q84 extends edc {
    static {
        edc.h(new edc());
    }

    public static fdc i(String str, CharSequence charSequence, int i) {
        fdc L = fdc.L(q84.class);
        L.b = false;
        L.A = i;
        L.m = str;
        L.n = charSequence;
        return L;
    }

    @Override
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        ((r84) view).a(fdcVar.A, fdcVar.m, fdcVar.n);
    }

    @Override
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new r84(0, ysbVar, context);
    }
}
