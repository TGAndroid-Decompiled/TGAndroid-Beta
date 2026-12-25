package defpackage;

import android.content.Context;
import android.view.View;
public final class ea4 extends xrc {
    public static final int b = 0;

    static {
        xrc.h(new xrc());
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        fa4 fa4Var = (fa4) view;
        fa4Var.n = (cxc) yrcVar.H;
        fa4Var.r = yrcVar;
        fa4Var.b(yrcVar.A, false);
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new fa4(context, z6cVar);
    }
}
