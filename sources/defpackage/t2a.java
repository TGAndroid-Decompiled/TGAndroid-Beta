package defpackage;

import android.content.Context;
import android.view.View;
public final class t2a extends xrc {
    public static final int b = 0;

    static {
        xrc.h(new xrc());
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        ((v2a) view).d((mn0) yrcVar.H, (s2a) yrcVar.I, yrcVar.s);
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        v2a v2aVar = new v2a(context, z6cVar);
        v2aVar.setBackground(new hx9(d7c.u0(d7c.X5, z6cVar)));
        return v2aVar;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
