package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
public final class j49 extends u6f {
    public static final int b = 0;

    static {
        u6f.h(new u6f());
    }

    @Override
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        ule uleVar;
        od6 od6Var = (od6) view;
        od6Var.setGravity(v6fVar.A);
        Object obj = v6fVar.I;
        Typeface typeface = null;
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            Object obj2 = v6fVar.H;
            if (obj2 instanceof ule) {
                uleVar = (ule) obj2;
            } else {
                uleVar = null;
            }
            ane.X(od6Var, intValue, uleVar);
        } else {
            zme zmeVar = ane.a;
            od6Var.setTag(2131296711, null);
            od6Var.setTextColor((int) v6fVar.C);
        }
        od6Var.setTextSize(1, v6fVar.B);
        if (v6fVar.r) {
            typeface = nm.o();
        }
        od6Var.setTypeface(typeface);
        int i = v6fVar.i;
        od6Var.setPadding(i, 0, i, v6fVar.k);
        od6Var.setText(v6fVar.m);
    }

    @Override
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new ik(context, null, (byte) 9);
    }
}
