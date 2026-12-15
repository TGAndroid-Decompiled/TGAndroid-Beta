package defpackage;

import android.content.Context;
import android.view.View;
public final class cs9 extends jic {
    public static final int b = 0;

    static {
        jic.h(new jic());
    }

    @Override
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        ((ds9) view).g((wl0) kicVar.H, (bs9) kicVar.I);
    }

    @Override
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new ds9(i, cybVar, context);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
