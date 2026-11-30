package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
public final class qx8 extends zbc {
    public static final int b = 0;

    static {
        zbc.h(new zbc());
    }

    @Override
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        trb trbVar;
        v86 v86Var = (v86) view;
        v86Var.setGravity(accVar.A);
        Object obj = accVar.I;
        Typeface typeface = null;
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            Object obj2 = accVar.H;
            if (obj2 instanceof trb) {
                trbVar = (trb) obj2;
            } else {
                trbVar = null;
            }
            vsb.X(v86Var, intValue, trbVar);
        } else {
            usb usbVar = vsb.a;
            v86Var.setTag(2131296711, null);
            v86Var.setTextColor((int) accVar.C);
        }
        v86Var.setTextSize(1, accVar.B);
        if (accVar.r) {
            typeface = hl.o();
        }
        v86Var.setTypeface(typeface);
        int i = accVar.i;
        v86Var.setPadding(i, 0, i, accVar.k);
        v86Var.setText(accVar.m);
    }

    @Override
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new c21(context, null, (byte) 7);
    }
}
