package defpackage;

import android.content.Context;
import android.view.View;
public final class co9 extends jic {
    public static final int b = 0;

    static {
        jic.h(new jic());
    }

    @Override
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        do9 do9Var = (do9) view;
        wl0 wl0Var = (wl0) kicVar.H;
        do9Var.a = wl0Var;
        do9Var.F = (bo9) kicVar.I;
        do9Var.c(wl0Var);
        do9Var.h();
    }

    @Override
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        do9 do9Var = new do9(i, cybVar, context);
        do9Var.setBackground(new tp9(gyb.u0(gyb.X5, cybVar)));
        return do9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
