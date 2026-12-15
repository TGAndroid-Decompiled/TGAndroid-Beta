package defpackage;

import android.content.Context;
import android.view.View;
public final class uq2 extends yhc {
    public static final int b = 0;

    static {
        yhc.h(new yhc());
    }

    @Override
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        long j = zhcVar.C;
        ((vq2) view).a((int) j, (int) (j >>> 32), zhcVar.k, zhcVar.m, zhcVar.o, zhcVar.r);
    }

    @Override
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new vq2(rxbVar, context, false);
    }
}
