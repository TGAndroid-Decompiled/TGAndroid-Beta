package defpackage;

import android.content.Context;
import android.view.View;
public final class ro9 extends jic {
    public static final int b = 0;

    static {
        jic.h(new jic());
    }

    @Override
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        so9 so9Var = (so9) view;
        wl0 wl0Var = (wl0) kicVar.H;
        so9Var.a = wl0Var;
        so9Var.w = (mq9) kicVar.I;
        so9Var.x = ki6.a0;
        so9Var.c(wl0Var);
    }

    @Override
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new so9(context, cybVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
