package defpackage;

import android.content.Context;
import android.view.View;
public final class g64 extends jic {
    public static final int b = 0;

    static {
        jic.h(new jic());
    }

    @Override
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        h64 h64Var = (h64) view;
        h64Var.n = (cnc) kicVar.H;
        h64Var.r = kicVar;
        h64Var.b(kicVar.A, false);
    }

    @Override
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new h64(context, cybVar);
    }
}
