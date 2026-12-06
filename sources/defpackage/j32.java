package defpackage;

import android.content.Context;
import android.view.View;
public final class j32 extends xfc {
    static {
        xfc.h(new xfc());
    }

    public static yfc i(CharSequence charSequence, String str) {
        yfc L = yfc.L(j32.class);
        L.m = str;
        L.n = charSequence;
        return L;
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        k32 k32Var = (k32) view;
        CharSequence charSequence = yfcVar.m;
        CharSequence charSequence2 = yfcVar.n;
        k32Var.b.setText(charSequence);
        k32Var.c.setText(charSequence2);
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new k32(context, nvbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
