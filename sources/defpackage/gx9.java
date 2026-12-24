package defpackage;

import android.content.Context;
import android.view.View;
public final class gx9 extends gtc {
    public static final int b = 0;

    static {
        gtc.h(new gtc());
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        hx9 hx9Var = (hx9) view;
        nn0 nn0Var = (nn0) htcVar.H;
        hx9Var.a = nn0Var;
        hx9Var.w = (az9) htcVar.I;
        hx9Var.x = xo6.a0;
        hx9Var.c(nn0Var);
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new hx9(context, h8cVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
