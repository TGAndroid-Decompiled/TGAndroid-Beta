package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
public final class dz8 extends zef {
    public static final int b = 0;

    static {
        zef.h(new zef());
    }

    @Override
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        wue wueVar;
        aa6 aa6Var = (aa6) view;
        aa6Var.setGravity(affVar.A);
        Object obj = affVar.I;
        Typeface typeface = null;
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            Object obj2 = affVar.H;
            if (obj2 instanceof wue) {
                wueVar = (wue) obj2;
            } else {
                wueVar = null;
            }
            bwe.X(aa6Var, intValue, wueVar);
        } else {
            awe aweVar = bwe.a;
            aa6Var.setTag(2131296711, null);
            aa6Var.setTextColor((int) affVar.C);
        }
        aa6Var.setTextSize(1, affVar.B);
        if (affVar.r) {
            typeface = pm.o();
        }
        aa6Var.setTypeface(typeface);
        int i = affVar.i;
        aa6Var.setPadding(i, 0, i, affVar.k);
        aa6Var.setText(affVar.m);
    }

    @Override
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new kk(context, null, (byte) 9);
    }
}
