package defpackage;

import android.content.Context;
import android.view.View;
public final class v0b extends vjc {
    public final a1b Q;

    public v0b(a1b a1bVar, gg9 gg9Var, Context context, int i, ir8 ir8Var, cyb cybVar) {
        super(gg9Var, context, i, 0, true, ir8Var, cybVar);
        this.Q = a1bVar;
    }

    @Override
    public final void t(hh9 hh9Var, int i) {
        super.t(hh9Var, i);
        View view = hh9Var.a;
        if (!(view instanceof y0b)) {
            return;
        }
        y0b y0bVar = (y0b) view;
        w0b w0bVar = y0bVar.w;
        boolean V0 = this.Q.V0(w0bVar);
        y0bVar.c.g(V0, false);
        y0bVar.r.a(V0, false);
        y0bVar.setOnClickListener(new ny8(this, w0bVar, (byte) 19));
    }
}
