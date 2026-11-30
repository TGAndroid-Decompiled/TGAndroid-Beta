package defpackage;

import android.content.Context;
import android.view.View;
public final class to2 extends zbc {
    public static final int b = 0;

    static {
        zbc.h(new zbc());
    }

    @Override
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        long j = accVar.C;
        ((uo2) view).a((int) j, (int) (j >>> 32), accVar.k, accVar.m, accVar.o, accVar.r);
    }

    @Override
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new uo2(trbVar, context, false);
    }
}
