package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
public final class t09 extends qfc {
    public static final int b = 0;

    static {
        qfc.h(new qfc());
    }

    @Override
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        hvb hvbVar;
        ya6 ya6Var = (ya6) view;
        ya6Var.setGravity(rfcVar.A);
        Object obj = rfcVar.I;
        Typeface typeface = null;
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            Object obj2 = rfcVar.H;
            if (obj2 instanceof hvb) {
                hvbVar = (hvb) obj2;
            } else {
                hvbVar = null;
            }
            jwb.X(ya6Var, intValue, hvbVar);
        } else {
            iwb iwbVar = jwb.a;
            ya6Var.setTag(2131296711, null);
            ya6Var.setTextColor((int) rfcVar.C);
        }
        ya6Var.setTextSize(1, rfcVar.B);
        if (rfcVar.r) {
            typeface = pl.o();
        }
        ya6Var.setTypeface(typeface);
        int i = rfcVar.i;
        ya6Var.setPadding(i, 0, i, rfcVar.k);
        ya6Var.setText(rfcVar.m);
    }

    @Override
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new a31(context, null, (byte) 7);
    }
}
