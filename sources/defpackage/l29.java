package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
public final class l29 extends rgc {
    public static final int b = 0;

    static {
        rgc.h(new rgc());
    }

    @Override
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        iwb iwbVar;
        ic6 ic6Var = (ic6) view;
        ic6Var.setGravity(sgcVar.A);
        Object obj = sgcVar.I;
        Typeface typeface = null;
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            Object obj2 = sgcVar.H;
            if (obj2 instanceof iwb) {
                iwbVar = (iwb) obj2;
            } else {
                iwbVar = null;
            }
            lxb.X(ic6Var, intValue, iwbVar);
        } else {
            kxb kxbVar = lxb.a;
            ic6Var.setTag(2131296711, null);
            ic6Var.setTextColor((int) sgcVar.C);
        }
        ic6Var.setTextSize(1, sgcVar.B);
        if (sgcVar.r) {
            typeface = bm.o();
        }
        ic6Var.setTypeface(typeface);
        int i = sgcVar.i;
        ic6Var.setPadding(i, 0, i, sgcVar.k);
        ic6Var.setText(sgcVar.m);
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new k31(context, null, (byte) 7);
    }
}
