package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
public final class j39 extends jic {
    public static final int b = 0;

    static {
        jic.h(new jic());
    }

    @Override
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        cyb cybVar;
        id6 id6Var = (id6) view;
        id6Var.setGravity(kicVar.A);
        Object obj = kicVar.I;
        Typeface typeface = null;
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            Object obj2 = kicVar.H;
            if (obj2 instanceof cyb) {
                cybVar = (cyb) obj2;
            } else {
                cybVar = null;
            }
            izb.X(id6Var, intValue, cybVar);
        } else {
            hzb hzbVar = izb.a;
            id6Var.setTag(2131296711, null);
            id6Var.setTextColor((int) kicVar.C);
        }
        id6Var.setTextSize(1, kicVar.B);
        if (kicVar.r) {
            typeface = bm.o();
        }
        id6Var.setTypeface(typeface);
        int i = kicVar.i;
        id6Var.setPadding(i, 0, i, kicVar.k);
        id6Var.setText(kicVar.m);
    }

    @Override
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new k31(context, null, (byte) 7);
    }
}
