package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
public final class qa9 extends xrc {
    public static final int b = 0;

    static {
        xrc.h(new xrc());
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        z6c z6cVar;
        tj6 tj6Var = (tj6) view;
        tj6Var.setGravity(yrcVar.A);
        Object obj = yrcVar.I;
        Typeface typeface = null;
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            Object obj2 = yrcVar.H;
            if (obj2 instanceof z6c) {
                z6cVar = (z6c) obj2;
            } else {
                z6cVar = null;
            }
            f8c.X(tj6Var, intValue, z6cVar);
        } else {
            e8c e8cVar = f8c.a;
            tj6Var.setTag(2131296711, null);
            tj6Var.setTextColor((int) yrcVar.C);
        }
        tj6Var.setTextSize(1, yrcVar.B);
        if (yrcVar.r) {
            typeface = cn.o();
        }
        tj6Var.setTypeface(typeface);
        int i = yrcVar.i;
        tj6Var.setPadding(i, 0, i, yrcVar.k);
        tj6Var.setText(yrcVar.m);
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new a51(context, null, (byte) 7);
    }
}
