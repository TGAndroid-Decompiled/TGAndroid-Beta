package defpackage;

import android.content.Context;
import android.view.View;
public final class uq2 extends jic {
    public static final int b = 0;

    static {
        jic.h(new jic());
    }

    @Override
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        long j = kicVar.C;
        ((vq2) view).a((int) j, (int) (j >>> 32), kicVar.k, kicVar.m, kicVar.o, kicVar.r);
    }

    @Override
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new vq2(cybVar, context, false);
    }
}
