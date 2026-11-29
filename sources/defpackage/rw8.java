package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
public final class rw8 extends dbc {
    public static final int b = 0;

    static {
        dbc.h(new dbc());
    }

    @Override
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        wqb wqbVar;
        n86 n86Var = (n86) view;
        n86Var.setGravity(ebcVar.A);
        Object obj = ebcVar.I;
        Typeface typeface = null;
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            Object obj2 = ebcVar.H;
            if (obj2 instanceof wqb) {
                wqbVar = (wqb) obj2;
            } else {
                wqbVar = null;
            }
            asb.X(n86Var, intValue, wqbVar);
        } else {
            zrb zrbVar = asb.a;
            n86Var.setTag(2131296711, null);
            n86Var.setTextColor((int) ebcVar.C);
        }
        n86Var.setTextSize(1, ebcVar.B);
        if (ebcVar.r) {
            typeface = hm.o();
        }
        n86Var.setTypeface(typeface);
        int i = ebcVar.i;
        n86Var.setPadding(i, 0, i, ebcVar.k);
        n86Var.setText(ebcVar.m);
    }

    @Override
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new b31(context, null, (byte) 8);
    }
}
