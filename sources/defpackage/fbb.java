package defpackage;

import android.content.Context;
import android.view.View;
public final class fbb extends xfc {
    public static final int b = 0;

    static {
        xfc.h(new xfc());
    }

    @Override
    public final void a(ce9 ce9Var, View view, yfc yfcVar) {
        boolean z;
        gbb gbbVar = (gbb) view;
        boolean z2 = false;
        if (yfcVar != null && yfcVar.e) {
            z = true;
        } else {
            z = false;
        }
        gbbVar.b(z, true);
        if ((ce9Var instanceof mhc) && ((mhc) ce9Var).l3) {
            z2 = true;
        }
        gbbVar.c(z2);
    }

    @Override
    public final void b(android.view.View r4, defpackage.yfc r5, boolean r6, defpackage.hhc r7, defpackage.mhc r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fbb.b(android.view.View, yfc, boolean, hhc, mhc):void");
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        gbb gbbVar = new gbb(context, 1);
        if (ce9Var instanceof mhc) {
            gbbVar.setOnReorderButtonTouchListener(new h8((mhc) ce9Var, gbbVar, (byte) 7));
        }
        return gbbVar;
    }
}
