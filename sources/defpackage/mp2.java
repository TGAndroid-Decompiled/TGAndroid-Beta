package defpackage;

import android.content.Context;
import android.view.View;
public final class mp2 extends gdc {
    public static final int b = 0;

    static {
        gdc.h(new gdc());
    }

    @Override
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        long j = hdcVar.C;
        ((np2) view).a((int) j, (int) (j >>> 32), hdcVar.k, hdcVar.m, hdcVar.o, hdcVar.r);
    }

    @Override
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new np2(atbVar, context, false);
    }
}
