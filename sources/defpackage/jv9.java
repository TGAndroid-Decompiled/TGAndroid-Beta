package defpackage;

import android.content.Context;
import android.view.View;
public final class jv9 extends xrc {
    public static final int b = 0;

    static {
        xrc.h(new xrc());
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        ((kv9) view).j((mn0) yrcVar.H, (uy9) yrcVar.I);
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        kv9 kv9Var = new kv9(i, z6cVar, context);
        kv9Var.setBackground(new hx9(d7c.u0(d7c.X5, z6cVar)));
        return kv9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
