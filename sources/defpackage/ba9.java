package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
public final class ba9 extends yqc {
    public static final int b = 0;

    static {
        yqc.h(new yqc());
    }

    @Override
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        f6c f6cVar;
        mi6 mi6Var = (mi6) view;
        mi6Var.setGravity(zqcVar.A);
        Object obj = zqcVar.I;
        Typeface typeface = null;
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            Object obj2 = zqcVar.H;
            if (obj2 instanceof f6c) {
                f6cVar = (f6c) obj2;
            } else {
                f6cVar = null;
            }
            m7c.X(mi6Var, intValue, f6cVar);
        } else {
            l7c l7cVar = m7c.a;
            mi6Var.setTag(2131296711, null);
            mi6Var.setTextColor((int) zqcVar.C);
        }
        mi6Var.setTextSize(1, zqcVar.B);
        if (zqcVar.r) {
            typeface = cm.o();
        }
        mi6Var.setTypeface(typeface);
        int i = zqcVar.i;
        mi6Var.setPadding(i, 0, i, zqcVar.k);
        mi6Var.setText(zqcVar.m);
    }

    @Override
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new c41(context, null, (byte) 7);
    }
}
