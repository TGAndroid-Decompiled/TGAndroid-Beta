package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
public final class kz8 extends aec {
    public static final int b = 0;

    static {
        aec.h(new aec());
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        rtb rtbVar;
        ma6 ma6Var = (ma6) view;
        ma6Var.setGravity(becVar.A);
        Object obj = becVar.I;
        Typeface typeface = null;
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            Object obj2 = becVar.H;
            if (obj2 instanceof rtb) {
                rtbVar = (rtb) obj2;
            } else {
                rtbVar = null;
            }
            uub.X(ma6Var, intValue, rtbVar);
        } else {
            tub tubVar = uub.a;
            ma6Var.setTag(2131296711, null);
            ma6Var.setTextColor((int) becVar.C);
        }
        ma6Var.setTextSize(1, becVar.B);
        if (becVar.r) {
            typeface = ol.o();
        }
        ma6Var.setTypeface(typeface);
        int i = becVar.i;
        ma6Var.setPadding(i, 0, i, becVar.k);
        ma6Var.setText(becVar.m);
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new z21(context, null, (byte) 7);
    }
}
