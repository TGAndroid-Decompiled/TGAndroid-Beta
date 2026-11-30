package defpackage;

import android.content.Context;
import android.view.View;
public final class lg9 extends zbc {
    static {
        zbc.h(new zbc());
    }

    public static acc i(String str) {
        acc K = acc.K(lg9.class);
        K.m = str;
        return K;
    }

    @Override
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        ((mg9) view).set(accVar.m);
    }

    @Override
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new mg9(context, trbVar);
    }
}
