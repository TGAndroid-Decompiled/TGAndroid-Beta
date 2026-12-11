package defpackage;

import android.content.Context;
import android.view.View;
public final class vja extends fgc {
    public static final int b = 0;

    static {
        fgc.h(new fgc());
    }

    @Override
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        Object obj = ggcVar.H;
        if (obj instanceof d09) {
            d09 d09Var = (d09) obj;
            ((xja) view).b(ggcVar.m, d09Var.d, d09Var.e, z);
        } else if (obj instanceof xh7) {
            ((xja) view).a(ggcVar.m, ((xh7) obj).b, true, z);
        }
    }

    @Override
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new xja(context);
    }
}
