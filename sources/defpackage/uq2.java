package defpackage;

import android.content.Context;
import android.view.View;
public final class uq2 extends hic {
    public static final int b = 0;

    static {
        hic.h(new hic());
    }

    @Override
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        long j = iicVar.C;
        ((vq2) view).a((int) j, (int) (j >>> 32), iicVar.k, iicVar.m, iicVar.o, iicVar.r);
    }

    @Override
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new vq2(aybVar, context, false);
    }
}
