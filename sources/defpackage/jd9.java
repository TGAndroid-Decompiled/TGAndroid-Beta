package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
public final class jd9 extends fgc {
    public static final int b = 0;

    static {
        fgc.h(new fgc());
    }

    @Override
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        mb7 mb7Var = (mb7) view;
        mb7Var.a((TLObject) ggcVar.H, ggcVar.A, true);
        mb7Var.setOnClickListener(ggcVar.E);
    }

    @Override
    public final boolean c(ggc ggcVar, ggc ggcVar2) {
        if (ggcVar.C == ggcVar2.C) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        mb7 mb7Var = new mb7(context);
        mb7Var.setBackground(jwb.M0(false));
        return mb7Var;
    }

    @Override
    public final boolean e(ggc ggcVar, ggc ggcVar2) {
        if (ggcVar.C == ggcVar2.C) {
            return true;
        }
        return false;
    }
}
