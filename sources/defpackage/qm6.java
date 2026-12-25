package defpackage;

import android.content.Context;
import android.view.View;
public final class qm6 extends xrc {
    public static final int b = 0;

    static {
        xrc.h(new xrc());
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        ((rm6) view).set((tm6) yrcVar.H);
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new rm6(context);
    }

    @Override
    public final boolean e(yrc yrcVar, yrc yrcVar2) {
        if (yrcVar.H == yrcVar2.H) {
            return true;
        }
        return false;
    }
}
