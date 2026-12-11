package defpackage;

import android.content.Context;
import android.view.View;
public final class uh1 extends fgc {
    public static final int b = 0;

    static {
        fgc.h(new fgc());
    }

    @Override
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        vh1 vh1Var = (vh1) view;
        CharSequence charSequence = ggcVar.m;
        CharSequence charSequence2 = ggcVar.n;
        vh1Var.setText(charSequence);
        vh1Var.r.setText(charSequence2);
    }

    @Override
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new vh1(context, ewbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
