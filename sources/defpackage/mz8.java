package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
public final class mz8 extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        stb stbVar;
        oa6 oa6Var = (oa6) view;
        oa6Var.setGravity(cecVar.A);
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
            uub.X(oa6Var, intValue, stbVar);
        } else {
            tub tubVar = uub.a;
            oa6Var.setTag(2131296711, null);
            oa6Var.setTextColor((int) cecVar.C);
        }
        oa6Var.setTextSize(1, cecVar.B);
        if (cecVar.r) {
            typeface = pl.o();
        }
        oa6Var.setTypeface(typeface);
        int i = cecVar.i;
        oa6Var.setPadding(i, 0, i, cecVar.k);
        oa6Var.setText(cecVar.m);
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new a31(context, null, (byte) 7);
    }
}
