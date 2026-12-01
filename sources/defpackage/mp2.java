package defpackage;

import android.content.Context;
import android.view.View;
public final class mp2 extends bdc {
    public static final int b = 0;

    static {
        bdc.h(new bdc());
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        long j = cdcVar.C;
        ((np2) view).a((int) j, (int) (j >>> 32), cdcVar.k, cdcVar.m, cdcVar.o, cdcVar.r);
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        return new np2(vsbVar, context, false);
    }
}
