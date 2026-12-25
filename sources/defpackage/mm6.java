package defpackage;

import android.content.Context;
import android.view.View;
public final class mm6 extends xrc {
    public static final int b = 0;

    static {
        xrc.h(new xrc());
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        ((nm6) view).set((sm6) yrcVar.H);
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        nm6 nm6Var = new nm6(i, context, false);
        nm6Var.setLayoutParams(new ho9(-2, -2));
        return nm6Var;
    }

    @Override
    public final boolean e(yrc yrcVar, yrc yrcVar2) {
        if (yrcVar.H == yrcVar2.H) {
            return true;
        }
        return false;
    }
}
