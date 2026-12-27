package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
public final class lb9 extends kce {
    public static final int b = 0;

    static {
        kce.h(new kce());
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        krd krdVar;
        pj6 pj6Var = (pj6) view;
        pj6Var.setGravity(lceVar.A);
        Object obj = lceVar.I;
        Typeface typeface = null;
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            Object obj2 = lceVar.H;
            if (obj2 instanceof krd) {
                krdVar = (krd) obj2;
            } else {
                krdVar = null;
            }
            qsd.X(pj6Var, intValue, krdVar);
        } else {
            psd psdVar = qsd.a;
            pj6Var.setTag(2131296711, null);
            pj6Var.setTextColor((int) lceVar.C);
        }
        pj6Var.setTextSize(1, lceVar.B);
        if (lceVar.r) {
            typeface = an.o();
        }
        pj6Var.setTypeface(typeface);
        int i = lceVar.i;
        pj6Var.setPadding(i, 0, i, lceVar.k);
        pj6Var.setText(lceVar.m);
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new w41(context, null, (byte) 7);
    }
}
