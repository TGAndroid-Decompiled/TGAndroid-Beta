package defpackage;

import android.content.Context;
import android.view.View;
public final class k7b extends zbc {
    public static final int b = 0;

    static {
        zbc.h(new zbc());
    }

    @Override
    public final void a(ra9 ra9Var, View view, acc accVar) {
        boolean z;
        l7b l7bVar = (l7b) view;
        boolean z2 = false;
        if (accVar != null && accVar.e) {
            z = true;
        } else {
            z = false;
        }
        l7bVar.b(z, true);
        if ((ra9Var instanceof odc) && ((odc) ra9Var).k3) {
            z2 = true;
        }
        l7bVar.c(z2);
    }

    @Override
    public final void b(android.view.View r4, defpackage.acc r5, boolean r6, defpackage.jdc r7, defpackage.odc r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k7b.b(android.view.View, acc, boolean, jdc, odc):void");
    }

    @Override
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        l7b l7bVar = new l7b(context, 1);
        if (ra9Var instanceof odc) {
            l7bVar.setOnReorderButtonTouchListener(new f8((odc) ra9Var, l7bVar, (byte) 7));
        }
        return l7bVar;
    }
}
