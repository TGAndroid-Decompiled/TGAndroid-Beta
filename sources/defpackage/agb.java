package defpackage;

import android.content.Context;
import android.view.View;
public final class agb extends fgc {
    public static final int c = 0;
    public ws2 b;

    static {
        fgc.h(new fgc());
    }

    @Override
    public final void a(ye9 ye9Var, View view, ggc ggcVar) {
        boolean z;
        hra hraVar = (hra) view;
        if (ggcVar != null && ggcVar.h) {
            z = true;
        } else {
            z = false;
        }
        hraVar.l(z, false);
    }

    @Override
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        hra hraVar = (hra) view;
        hraVar.k(ggcVar.w, (ca7) ggcVar.H, false);
        hraVar.i(ggcVar.e, false);
        hraVar.l(ggcVar.h, false);
    }

    @Override
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        if (this.b == null) {
            this.b = new ws2(context, ewbVar);
        }
        hra hraVar = new hra(context, this.b, i);
        hraVar.x0 = true;
        hraVar.e0 = true;
        return hraVar;
    }

    @Override
    public final boolean e(ggc ggcVar, ggc ggcVar2) {
        if (ggcVar.r == ggcVar2.r && ggcVar.e == ggcVar2.e && ggcVar.C == ggcVar2.C) {
            return true;
        }
        return false;
    }
}
