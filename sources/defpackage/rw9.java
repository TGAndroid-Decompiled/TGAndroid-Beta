package defpackage;

import android.content.Context;
import android.view.View;
public final class rw9 extends gtc {
    public static final int b = 0;

    static {
        gtc.h(new gtc());
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        sw9 sw9Var = (sw9) view;
        nn0 nn0Var = (nn0) htcVar.H;
        sw9Var.a = nn0Var;
        sw9Var.I = (qw9) htcVar.I;
        sw9Var.c(nn0Var);
        sw9Var.j();
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        sw9 sw9Var = new sw9(i, h8cVar, context);
        sw9Var.setBackground(new iy9(l8c.u0(l8c.X5, h8cVar)));
        return sw9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
