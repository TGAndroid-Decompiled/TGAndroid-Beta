package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
public final class g39 extends fic {
    public static final int b = 0;

    static {
        fic.h(new fic());
    }

    @Override
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        yxb yxbVar;
        fd6 fd6Var = (fd6) view;
        fd6Var.setGravity(gicVar.A);
        Object obj = gicVar.I;
        Typeface typeface = null;
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            Object obj2 = gicVar.H;
            if (obj2 instanceof yxb) {
                yxbVar = (yxb) obj2;
            } else {
                yxbVar = null;
            }
            ezb.X(fd6Var, intValue, yxbVar);
        } else {
            dzb dzbVar = ezb.a;
            fd6Var.setTag(2131296711, null);
            fd6Var.setTextColor((int) gicVar.C);
        }
        fd6Var.setTextSize(1, gicVar.B);
        if (gicVar.r) {
            typeface = bm.o();
        }
        fd6Var.setTypeface(typeface);
        int i = gicVar.i;
        fd6Var.setPadding(i, 0, i, gicVar.k);
        fd6Var.setText(gicVar.m);
    }

    @Override
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new k31(context, null, (byte) 7);
    }
}
