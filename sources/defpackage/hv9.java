package defpackage;

import android.content.Context;
import android.view.View;
public final class hv9 extends jic {
    public static final int b = 0;

    static {
        jic.h(new jic());
    }

    @Override
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        ((jv9) view).d((wl0) kicVar.H, (gv9) kicVar.I, kicVar.s);
    }

    @Override
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        jv9 jv9Var = new jv9(context, cybVar);
        jv9Var.setBackground(new tp9(gyb.u0(gyb.X5, cybVar)));
        return jv9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
