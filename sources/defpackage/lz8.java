package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
public final class lz8 extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        stb stbVar;
        na6 na6Var = (na6) view;
        na6Var.setGravity(cecVar.A);
        Object obj = cecVar.I;
        Typeface typeface = null;
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            Object obj2 = cecVar.H;
            if (obj2 instanceof stb) {
                stbVar = (stb) obj2;
            } else {
                stbVar = null;
            }
            vub.X(na6Var, intValue, stbVar);
        } else {
            uub uubVar = vub.a;
            na6Var.setTag(2131296711, null);
            na6Var.setTextColor((int) cecVar.C);
        }
        na6Var.setTextSize(1, cecVar.B);
        if (cecVar.r) {
            typeface = ol.o();
        }
        na6Var.setTypeface(typeface);
        int i = cecVar.i;
        na6Var.setPadding(i, 0, i, cecVar.k);
        na6Var.setText(cecVar.m);
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new z21(context, null, (byte) 7);
    }
}
