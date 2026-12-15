package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
public final class h39 extends hic {
    public static final int b = 0;

    static {
        hic.h(new hic());
    }

    @Override
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        ayb aybVar;
        gd6 gd6Var = (gd6) view;
        gd6Var.setGravity(iicVar.A);
        Object obj = iicVar.I;
        Typeface typeface = null;
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            Object obj2 = iicVar.H;
            if (obj2 instanceof ayb) {
                aybVar = (ayb) obj2;
            } else {
                aybVar = null;
            }
            gzb.X(gd6Var, intValue, aybVar);
        } else {
            fzb fzbVar = gzb.a;
            gd6Var.setTag(2131296711, null);
            gd6Var.setTextColor((int) iicVar.C);
        }
        gd6Var.setTextSize(1, iicVar.B);
        if (iicVar.r) {
            typeface = bm.o();
        }
        gd6Var.setTypeface(typeface);
        int i = iicVar.i;
        gd6Var.setPadding(i, 0, i, iicVar.k);
        gd6Var.setText(iicVar.m);
    }

    @Override
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new k31(context, null, (byte) 7);
    }
}
