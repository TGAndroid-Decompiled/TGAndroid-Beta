package defpackage;

import android.content.Context;
import android.view.View;
public final class fs0 extends qfc {
    public static final int b = 0;

    static {
        qfc.h(new qfc());
    }

    @Override
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        gs0 gs0Var = (gs0) view;
        fcc fccVar = (fcc) rfcVar.H;
        gs0Var.a.setText(fccVar.b);
        gs0Var.b.setText(fccVar.c);
        if (gs0Var.c != z) {
            gs0Var.invalidate();
        }
        gs0Var.c = z;
        gs0Var.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new gs0(context);
    }
}
