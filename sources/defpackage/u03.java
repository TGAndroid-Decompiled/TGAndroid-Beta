package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class u03 extends fgc {
    public static final int b = 0;

    static {
        fgc.h(new fgc());
    }

    @Override
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        laa laaVar = (laa) view;
        laaVar.w = (TLRPC.TL_help_country) ggcVar.H;
        laaVar.f();
        laaVar.setDivider(z);
        laaVar.c(ggcVar.e, false);
    }

    @Override
    public final boolean c(ggc ggcVar, ggc ggcVar2) {
        return ggcVar.J(ggcVar2);
    }

    @Override
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        laa laaVar = new laa(context, ewbVar);
        laaVar.setBackground(null);
        return laaVar;
    }

    @Override
    public final boolean e(ggc ggcVar, ggc ggcVar2) {
        return ggcVar.K(ggcVar2);
    }
}
