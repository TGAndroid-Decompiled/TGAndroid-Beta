package defpackage;

import android.content.Context;
import android.view.View;
public final class mp2 extends edc {
    public static final int b = 0;

    static {
        edc.h(new edc());
    }

    @Override
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        long j = fdcVar.C;
        ((np2) view).a((int) j, (int) (j >>> 32), fdcVar.k, fdcVar.m, fdcVar.o, fdcVar.r);
    }

    @Override
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new np2(ysbVar, context, false);
    }
}
