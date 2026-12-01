package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
public final class ty8 extends edc {
    public static final int b = 0;

    static {
        edc.h(new edc());
    }

    @Override
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        ysb ysbVar;
        t96 t96Var = (t96) view;
        t96Var.setGravity(fdcVar.A);
        Object obj = fdcVar.I;
        Typeface typeface = null;
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            Object obj2 = fdcVar.H;
            if (obj2 instanceof ysb) {
                ysbVar = (ysb) obj2;
            } else {
                ysbVar = null;
            }
            aub.X(t96Var, intValue, ysbVar);
        } else {
            ztb ztbVar = aub.a;
            t96Var.setTag(2131296711, null);
            t96Var.setTextColor((int) fdcVar.C);
        }
        t96Var.setTextSize(1, fdcVar.B);
        if (fdcVar.r) {
            typeface = gl.o();
        }
        t96Var.setTypeface(typeface);
        int i = fdcVar.i;
        t96Var.setPadding(i, 0, i, fdcVar.k);
        t96Var.setText(fdcVar.m);
    }

    @Override
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new n21(context, null, (byte) 7);
    }
}
