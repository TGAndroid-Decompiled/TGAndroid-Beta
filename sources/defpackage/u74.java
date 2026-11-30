package defpackage;

import android.content.Context;
import android.view.View;
public final class u74 extends zbc {
    static {
        zbc.h(new zbc());
    }

    public static acc i(String str, CharSequence charSequence, int i) {
        acc K = acc.K(u74.class);
        K.b = false;
        K.A = i;
        K.m = str;
        K.n = charSequence;
        return K;
    }

    @Override
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        ((v74) view).a(accVar.A, accVar.m, accVar.n);
    }

    @Override
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new v74(0, trbVar, context);
    }
}
