package defpackage;

import android.content.Context;
import android.view.View;
public final class qma extends fgc {
    public static final int b = 0;

    static {
        fgc.h(new fgc());
    }

    public static ggc i(mt6 mt6Var, ykc ykcVar) {
        ggc L = ggc.L(qma.class);
        L.H = mt6Var;
        L.I = ykcVar;
        return L;
    }

    @Override
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        rma rmaVar = (rma) view;
        Object obj = ggcVar.H;
        if (obj instanceof ca7) {
            rmaVar.f((ca7) obj, z);
        } else if (obj instanceof mt6) {
            mt6 mt6Var = (mt6) obj;
            rmaVar.setTag(mt6Var);
            rmaVar.f(mt6Var.e, z);
        }
        Object obj2 = ggcVar.I;
        if (obj2 instanceof ykc) {
            rmaVar.setNeedPlayMessageListener((ykc) obj2);
        }
        rmaVar.e(ggcVar.e, false);
    }

    @Override
    public final boolean c(ggc ggcVar, ggc ggcVar2) {
        if (ggcVar.d == ggcVar2.d && ggcVar.H == ggcVar2.H) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        rma rmaVar = new rma(0, ewbVar, context);
        rmaVar.setCheckForButtonPress(true);
        return rmaVar;
    }

    @Override
    public final boolean e(ggc ggcVar, ggc ggcVar2) {
        if (ggcVar.d == ggcVar2.d && ggcVar.H == ggcVar2.H) {
            return true;
        }
        return false;
    }
}
