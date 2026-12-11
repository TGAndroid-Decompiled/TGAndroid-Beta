package defpackage;

import android.content.Context;
import android.view.View;
public final class ff6 extends fgc {
    public static final int b = 0;

    static {
        fgc.h(new fgc());
    }

    @Override
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        ((gf6) view).set((if6) ggcVar.H);
    }

    @Override
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new gf6(context);
    }

    @Override
    public final boolean e(ggc ggcVar, ggc ggcVar2) {
        if (ggcVar.H == ggcVar2.H) {
            return true;
        }
        return false;
    }
}
