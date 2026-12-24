package defpackage;

import android.content.Context;
import android.view.View;
public final class kw9 extends gtc {
    public static final int b = 0;

    static {
        gtc.h(new gtc());
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        ((lw9) view).j((nn0) htcVar.H, (vz9) htcVar.I);
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        lw9 lw9Var = new lw9(i, h8cVar, context);
        lw9Var.setBackground(new iy9(l8c.u0(l8c.X5, h8cVar)));
        return lw9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
