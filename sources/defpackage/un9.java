package defpackage;

import android.content.Context;
import android.view.View;
public final class un9 extends jic {
    public static final int b = 0;

    static {
        jic.h(new jic());
    }

    @Override
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        ((vn9) view).h((wl0) kicVar.H, (gr9) kicVar.I);
    }

    @Override
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        vn9 vn9Var = new vn9(i, cybVar, context);
        vn9Var.setBackground(new tp9(gyb.u0(gyb.X5, cybVar)));
        return vn9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
