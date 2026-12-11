package defpackage;

import android.content.Context;
import android.view.View;
public final class iq2 extends fgc {
    public static final int b = 0;

    static {
        fgc.h(new fgc());
    }

    @Override
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        long j = ggcVar.C;
        ((jq2) view).a((int) j, (int) (j >>> 32), ggcVar.k, ggcVar.m, ggcVar.o, ggcVar.r);
    }

    @Override
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new jq2(ewbVar, context, false);
    }
}
