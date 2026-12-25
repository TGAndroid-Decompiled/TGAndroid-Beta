package defpackage;

import android.content.Context;
import android.view.View;
public final class bt2 extends xrc {
    public static final int b = 0;

    static {
        xrc.h(new xrc());
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        long j = yrcVar.C;
        ((ct2) view).a((int) j, (int) (j >>> 32), yrcVar.k, yrcVar.m, yrcVar.o, yrcVar.r);
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new ct2(z6cVar, context, false);
    }
}
