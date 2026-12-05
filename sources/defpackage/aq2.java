package defpackage;

import android.content.Context;
import android.view.View;
public final class aq2 extends qfc {
    public static final int b = 0;

    static {
        qfc.h(new qfc());
    }

    @Override
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        long j = rfcVar.C;
        ((bq2) view).a((int) j, (int) (j >>> 32), rfcVar.k, rfcVar.m, rfcVar.o, rfcVar.r);
    }

    @Override
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new bq2(hvbVar, context, false);
    }
}
