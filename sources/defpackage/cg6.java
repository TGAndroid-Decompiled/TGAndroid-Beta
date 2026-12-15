package defpackage;

import android.content.Context;
import android.view.View;
public final class cg6 extends jic {
    public static final int b = 0;

    static {
        jic.h(new jic());
    }

    @Override
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        ((dg6) view).set((ig6) kicVar.H);
    }

    @Override
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        dg6 dg6Var = new dg6(i, context, false);
        dg6Var.setLayoutParams(new tg9(-2, -2));
        return dg6Var;
    }

    @Override
    public final boolean e(kic kicVar, kic kicVar2) {
        if (kicVar.H == kicVar2.H) {
            return true;
        }
        return false;
    }
}
