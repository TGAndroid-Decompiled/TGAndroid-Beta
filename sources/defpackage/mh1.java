package defpackage;

import android.content.Context;
import android.view.View;
public final class mh1 extends qfc {
    public static final int b = 0;

    static {
        qfc.h(new qfc());
    }

    @Override
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        nh1 nh1Var = (nh1) view;
        CharSequence charSequence = rfcVar.m;
        CharSequence charSequence2 = rfcVar.n;
        nh1Var.setText(charSequence);
        nh1Var.r.setText(charSequence2);
    }

    @Override
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new nh1(context, hvbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
