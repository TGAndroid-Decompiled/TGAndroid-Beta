package defpackage;

import android.content.Context;
import android.view.View;
public final class kj9 extends zbc {
    public static final int b = 0;

    static {
        zbc.h(new zbc());
    }

    @Override
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        lj9 lj9Var = (lj9) view;
        mk0 mk0Var = (mk0) accVar.H;
        lj9Var.a = mk0Var;
        lj9Var.w = (cl9) accVar.I;
        lj9Var.x = xd6.a0;
        lj9Var.c(mk0Var);
    }

    @Override
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new lj9(context, trbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
