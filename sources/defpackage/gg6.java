package defpackage;

import android.content.Context;
import android.view.View;
public final class gg6 extends jic {
    public static final int b = 0;

    static {
        jic.h(new jic());
    }

    @Override
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        ((hg6) view).set((jg6) kicVar.H);
    }

    @Override
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new hg6(context);
    }

    @Override
    public final boolean e(kic kicVar, kic kicVar2) {
        if (kicVar.H == kicVar2.H) {
            return true;
        }
        return false;
    }
}
