package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
public final class d39 extends yhc {
    public static final int b = 0;

    static {
        yhc.h(new yhc());
    }

    @Override
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        rxb rxbVar;
        dd6 dd6Var = (dd6) view;
        dd6Var.setGravity(zhcVar.A);
        Object obj = zhcVar.I;
        Typeface typeface = null;
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            Object obj2 = zhcVar.H;
            if (obj2 instanceof rxb) {
                rxbVar = (rxb) obj2;
            } else {
                rxbVar = null;
            }
            xyb.X(dd6Var, intValue, rxbVar);
        } else {
            wyb wybVar = xyb.a;
            dd6Var.setTag(2131296711, null);
            dd6Var.setTextColor((int) zhcVar.C);
        }
        dd6Var.setTextSize(1, zhcVar.B);
        if (zhcVar.r) {
            typeface = bm.o();
        }
        dd6Var.setTypeface(typeface);
        int i = zhcVar.i;
        dd6Var.setPadding(i, 0, i, zhcVar.k);
        dd6Var.setText(zhcVar.m);
    }

    @Override
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new k31(context, null, (byte) 7);
    }
}
