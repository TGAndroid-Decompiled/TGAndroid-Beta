package defpackage;

import android.content.Context;
import android.view.View;
public final class sz9 extends xrc {
    public static final int b = 0;

    static {
        xrc.h(new xrc());
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        ((tz9) view).h((mn0) yrcVar.H, (fy9) yrcVar.I);
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new tz9(context, z6cVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
