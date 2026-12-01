package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
public final class uy8 extends gdc {
    public static final int b = 0;

    static {
        gdc.h(new gdc());
    }

    @Override
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        atb atbVar;
        t96 t96Var = (t96) view;
        t96Var.setGravity(hdcVar.A);
        Object obj = hdcVar.I;
        Typeface typeface = null;
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            Object obj2 = hdcVar.H;
            if (obj2 instanceof atb) {
                atbVar = (atb) obj2;
            } else {
                atbVar = null;
            }
            cub.X(t96Var, intValue, atbVar);
        } else {
            bub bubVar = cub.a;
            t96Var.setTag(2131296711, null);
            t96Var.setTextColor((int) hdcVar.C);
        }
        t96Var.setTextSize(1, hdcVar.B);
        if (hdcVar.r) {
            typeface = gl.o();
        }
        t96Var.setTypeface(typeface);
        int i = hdcVar.i;
        t96Var.setPadding(i, 0, i, hdcVar.k);
        t96Var.setText(hdcVar.m);
    }

    @Override
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new n21(context, null, (byte) 7);
    }
}
