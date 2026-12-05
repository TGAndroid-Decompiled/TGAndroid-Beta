package defpackage;

import android.content.Context;
import android.view.View;
public final class im9 extends qfc {
    public static final int b = 0;

    static {
        qfc.h(new qfc());
    }

    @Override
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        ((jm9) view).c = (kl0) rfcVar.H;
    }

    @Override
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new jm9(context, hvbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
