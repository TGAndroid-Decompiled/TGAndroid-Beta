package defpackage;

import android.content.Context;
import android.view.View;
public final class p8b extends edc {
    public static final int b = 0;

    static {
        edc.h(new edc());
    }

    @Override
    public final void a(tb9 tb9Var, View view, fdc fdcVar) {
        boolean z;
        q8b q8bVar = (q8b) view;
        boolean z2 = false;
        if (fdcVar != null && fdcVar.e) {
            z = true;
        } else {
            z = false;
        }
        q8bVar.b(z, true);
        if ((tb9Var instanceof tec) && ((tec) tb9Var).k3) {
            z2 = true;
        }
        q8bVar.c(z2);
    }

    @Override
    public final void b(android.view.View r4, defpackage.fdc r5, boolean r6, defpackage.oec r7, defpackage.tec r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p8b.b(android.view.View, fdc, boolean, oec, tec):void");
    }

    @Override
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        q8b q8bVar = new q8b(context, 1);
        if (tb9Var instanceof tec) {
            q8bVar.setOnReorderButtonTouchListener(new f8((tec) tb9Var, q8bVar, (byte) 7));
        }
        return q8bVar;
    }
}
