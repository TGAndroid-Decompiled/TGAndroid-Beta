package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
public final class c19 extends xfc {
    public static final int b = 0;

    static {
        xfc.h(new xfc());
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        nvb nvbVar;
        db6 db6Var = (db6) view;
        db6Var.setGravity(yfcVar.A);
        Object obj = yfcVar.I;
        Typeface typeface = null;
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            Object obj2 = yfcVar.H;
            if (obj2 instanceof nvb) {
                nvbVar = (nvb) obj2;
            } else {
                nvbVar = null;
            }
            qwb.X(db6Var, intValue, nvbVar);
        } else {
            pwb pwbVar = qwb.a;
            db6Var.setTag(2131296711, null);
            db6Var.setTextColor((int) yfcVar.C);
        }
        db6Var.setTextSize(1, yfcVar.B);
        if (yfcVar.r) {
            typeface = ul.o();
        }
        db6Var.setTypeface(typeface);
        int i = yfcVar.i;
        db6Var.setPadding(i, 0, i, yfcVar.k);
        db6Var.setText(yfcVar.m);
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new f31(context, null, (byte) 7);
    }
}
