package defpackage;

import android.content.Context;
import android.view.View;
public final class dt2 extends gtc {
    public static final int b = 0;

    static {
        gtc.h(new gtc());
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        long j = htcVar.C;
        ((et2) view).a((int) j, (int) (j >>> 32), htcVar.k, htcVar.m, htcVar.o, htcVar.r);
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new et2(h8cVar, context, false);
    }
}
