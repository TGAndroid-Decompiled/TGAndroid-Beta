package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
public final class qy8 extends bdc {
    public static final int b = 0;

    static {
        bdc.h(new bdc());
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        vsb vsbVar;
        t96 t96Var = (t96) view;
        t96Var.setGravity(cdcVar.A);
        Object obj = cdcVar.I;
        Typeface typeface = null;
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            Object obj2 = cdcVar.H;
            if (obj2 instanceof vsb) {
                vsbVar = (vsb) obj2;
            } else {
                vsbVar = null;
            }
            xtb.X(t96Var, intValue, vsbVar);
        } else {
            wtb wtbVar = xtb.a;
            t96Var.setTag(2131296711, null);
            t96Var.setTextColor((int) cdcVar.C);
        }
        t96Var.setTextSize(1, cdcVar.B);
        if (cdcVar.r) {
            typeface = gl.o();
        }
        t96Var.setTypeface(typeface);
        int i = cdcVar.i;
        t96Var.setPadding(i, 0, i, cdcVar.k);
        t96Var.setText(cdcVar.m);
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        return new n21(context, null, (byte) 7);
    }
}
