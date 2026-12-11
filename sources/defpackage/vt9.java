package defpackage;

import android.content.Context;
import android.view.View;
public final class vt9 extends fgc {
    public static final int b = 0;

    static {
        fgc.h(new fgc());
    }

    @Override
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        ((xt9) view).d((wl0) ggcVar.H, (ut9) ggcVar.I, ggcVar.s);
    }

    @Override
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        xt9 xt9Var = new xt9(context, ewbVar);
        xt9Var.setBackground(new ho9(jwb.w0(jwb.d6, ewbVar)));
        return xt9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
