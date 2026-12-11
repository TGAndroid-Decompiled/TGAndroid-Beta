package defpackage;

import android.content.Context;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;
public final class hc4 extends fgc {
    public static final int b = 0;

    static {
        fgc.h(new fgc());
    }

    @Override
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        kc4 kc4Var;
        oc4 oc4Var = (oc4) view;
        oc4Var.b0 = z;
        if (whcVar instanceof kc4) {
            kc4Var = (kc4) whcVar;
        } else {
            kc4Var = null;
        }
        oc4Var.setHost(kc4Var);
        if (oc4Var.J0 != 0.0f) {
            oc4Var.J0 = 0.0f;
            oc4Var.invalidate();
        }
        oc4Var.setScrimHidden(false);
        oc4Var.x((ca7) ggcVar.H, (ArrayList) ggcVar.I);
        oc4Var.invalidate();
    }

    @Override
    public final boolean c(ggc ggcVar, ggc ggcVar2) {
        if (ggcVar.H == ggcVar2.H && Objects.equals(ggcVar.I, ggcVar2.I) && ggcVar.j == ggcVar2.j) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new oc4(i, ewbVar, context);
    }

    @Override
    public final boolean e(ggc ggcVar, ggc ggcVar2) {
        if (ggcVar.d == ggcVar2.d && ggcVar.C == ggcVar2.C) {
            return true;
        }
        return false;
    }
}
