package defpackage;

import android.content.Context;
import android.view.View;
public final class qs0 extends fgc {
    public static final int b = 0;

    static {
        fgc.h(new fgc());
    }

    @Override
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        rs0 rs0Var = (rs0) view;
        zcc zccVar = (zcc) ggcVar.H;
        rs0Var.a.setText(zccVar.b);
        rs0Var.b.setText(zccVar.c);
        if (rs0Var.c != z) {
            rs0Var.invalidate();
        }
        rs0Var.c = z;
        rs0Var.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new rs0(context);
    }
}
