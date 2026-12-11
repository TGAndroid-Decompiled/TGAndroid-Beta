package defpackage;

import android.content.Context;
import android.view.View;
public final class j32 extends fgc {
    static {
        fgc.h(new fgc());
    }

    public static ggc i(CharSequence charSequence, String str) {
        ggc L = ggc.L(j32.class);
        L.m = str;
        L.n = charSequence;
        return L;
    }

    @Override
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        k32 k32Var = (k32) view;
        CharSequence charSequence = ggcVar.m;
        CharSequence charSequence2 = ggcVar.n;
        k32Var.b.setText(charSequence);
        k32Var.c.setText(charSequence2);
    }

    @Override
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new k32(context, ewbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
