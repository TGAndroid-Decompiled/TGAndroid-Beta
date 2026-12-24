package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
public final class pb9 extends gtc {
    public static final int b = 0;

    static {
        gtc.h(new gtc());
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        h8c h8cVar;
        vj6 vj6Var = (vj6) view;
        vj6Var.setGravity(htcVar.A);
        Object obj = htcVar.I;
        Typeface typeface = null;
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            Object obj2 = htcVar.H;
            if (obj2 instanceof h8c) {
                h8cVar = (h8c) obj2;
            } else {
                h8cVar = null;
            }
            n9c.X(vj6Var, intValue, h8cVar);
        } else {
            m9c m9cVar = n9c.a;
            vj6Var.setTag(2131296711, null);
            vj6Var.setTextColor((int) htcVar.C);
        }
        vj6Var.setTextSize(1, htcVar.B);
        if (htcVar.r) {
            typeface = cn.o();
        }
        vj6Var.setTypeface(typeface);
        int i = htcVar.i;
        vj6Var.setPadding(i, 0, i, htcVar.k);
        vj6Var.setText(htcVar.m);
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new c51(context, null, (byte) 7);
    }
}
