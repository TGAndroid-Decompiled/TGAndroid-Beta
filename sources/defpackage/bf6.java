package defpackage;

import android.content.Context;
import android.view.View;
public final class bf6 extends fgc {
    public static final int b = 0;

    static {
        fgc.h(new fgc());
    }

    @Override
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        ((cf6) view).set((hf6) ggcVar.H);
    }

    @Override
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        cf6 cf6Var = new cf6(i, context, false);
        cf6Var.setLayoutParams(new lf9(-2, -2));
        return cf6Var;
    }

    @Override
    public final boolean e(ggc ggcVar, ggc ggcVar2) {
        if (ggcVar.H == ggcVar2.H) {
            return true;
        }
        return false;
    }
}
