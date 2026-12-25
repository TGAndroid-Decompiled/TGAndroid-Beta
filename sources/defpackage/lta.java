package defpackage;

import android.content.Context;
import android.view.View;
public final class lta extends xrc {
    public static final int b = 0;

    static {
        xrc.h(new xrc());
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        ((mta) view).set(yrcVar.A);
    }

    @Override
    public final boolean c(yrc yrcVar, yrc yrcVar2) {
        if (yrcVar.A == yrcVar2.A) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new mta(context, z6cVar);
    }

    @Override
    public final boolean e(yrc yrcVar, yrc yrcVar2) {
        if (yrcVar.d == yrcVar2.d) {
            return true;
        }
        return false;
    }
}
