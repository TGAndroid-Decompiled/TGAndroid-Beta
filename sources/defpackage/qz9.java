package defpackage;

import android.content.Context;
import android.view.View;
public final class qz9 extends xrc {
    public static final int b = 0;

    static {
        xrc.h(new xrc());
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        ((rz9) view).h((mn0) yrcVar.H, (pz9) yrcVar.I);
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new rz9(i, z6cVar, context);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
