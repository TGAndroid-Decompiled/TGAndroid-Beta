package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
public final class hw8 extends sac {
    public static final int b = 0;

    static {
        sac.h(new sac());
    }

    @Override
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        kqb kqbVar;
        s76 s76Var = (s76) view;
        s76Var.setGravity(tacVar.A);
        Object obj = tacVar.I;
        Typeface typeface = null;
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            Object obj2 = tacVar.H;
            if (obj2 instanceof kqb) {
                kqbVar = (kqb) obj2;
            } else {
                kqbVar = null;
            }
            nrb.X(s76Var, intValue, kqbVar);
        } else {
            mrb mrbVar = nrb.a;
            s76Var.setTag(2131296711, null);
            s76Var.setTextColor((int) tacVar.C);
        }
        s76Var.setTextSize(1, tacVar.B);
        if (tacVar.r) {
            typeface = gl.o();
        }
        s76Var.setTypeface(typeface);
        int i = tacVar.i;
        s76Var.setPadding(i, 0, i, tacVar.k);
        s76Var.setText(tacVar.m);
    }

    @Override
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new c21(context, null, (byte) 7);
    }
}
