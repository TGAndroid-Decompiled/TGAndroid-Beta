package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
public final class a29 extends fgc {
    public static final int b = 0;

    static {
        fgc.h(new fgc());
    }

    @Override
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        ewb ewbVar;
        hc6 hc6Var = (hc6) view;
        hc6Var.setGravity(ggcVar.A);
        Object obj = ggcVar.I;
        Typeface typeface = null;
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            Object obj2 = ggcVar.H;
            if (obj2 instanceof ewb) {
                ewbVar = (ewb) obj2;
            } else {
                ewbVar = null;
            }
            hxb.X(hc6Var, intValue, ewbVar);
        } else {
            gxb gxbVar = hxb.a;
            hc6Var.setTag(2131296711, null);
            hc6Var.setTextColor((int) ggcVar.C);
        }
        hc6Var.setTextSize(1, ggcVar.B);
        if (ggcVar.r) {
            typeface = am.o();
        }
        hc6Var.setTypeface(typeface);
        int i = ggcVar.i;
        hc6Var.setPadding(i, 0, i, ggcVar.k);
        hc6Var.setText(ggcVar.m);
    }

    @Override
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new k31(context, null, (byte) 7);
    }
}
