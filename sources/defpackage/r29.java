package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
public final class r29 extends c3f {
    public static final int b = 0;

    static {
        c3f.h(new c3f());
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        wie wieVar;
        kd6 kd6Var = (kd6) view;
        kd6Var.setGravity(d3fVar.A);
        Object obj = d3fVar.I;
        Typeface typeface = null;
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            Object obj2 = d3fVar.H;
            if (obj2 instanceof wie) {
                wieVar = (wie) obj2;
            } else {
                wieVar = null;
            }
            cke.X(kd6Var, intValue, wieVar);
        } else {
            bke bkeVar = cke.a;
            kd6Var.setTag(2131296711, null);
            kd6Var.setTextColor((int) d3fVar.C);
        }
        kd6Var.setTextSize(1, d3fVar.B);
        if (d3fVar.r) {
            typeface = nm.o();
        }
        kd6Var.setTypeface(typeface);
        int i = d3fVar.i;
        kd6Var.setPadding(i, 0, i, d3fVar.k);
        kd6Var.setText(d3fVar.m);
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new ik(context, null, (byte) 9);
    }
}
