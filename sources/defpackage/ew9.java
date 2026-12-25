package defpackage;

import android.content.Context;
import android.view.View;
public final class ew9 extends xrc {
    public static final int b = 0;

    static {
        xrc.h(new xrc());
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        ((fw9) view).c = (mn0) yrcVar.H;
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new fw9(context, z6cVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
