package defpackage;

import android.content.Context;
import android.view.View;
public final class m8b extends bdc {
    public static final int b = 0;

    static {
        bdc.h(new bdc());
    }

    @Override
    public final void a(qb9 qb9Var, View view, cdc cdcVar) {
        boolean z;
        n8b n8bVar = (n8b) view;
        boolean z2 = false;
        if (cdcVar != null && cdcVar.e) {
            z = true;
        } else {
            z = false;
        }
        n8bVar.b(z, true);
        if ((qb9Var instanceof qec) && ((qec) qb9Var).k3) {
            z2 = true;
        }
        n8bVar.c(z2);
    }

    @Override
    public final void b(android.view.View r4, defpackage.cdc r5, boolean r6, defpackage.lec r7, defpackage.qec r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m8b.b(android.view.View, cdc, boolean, lec, qec):void");
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        n8b n8bVar = new n8b(context, 1);
        if (qb9Var instanceof qec) {
            n8bVar.setOnReorderButtonTouchListener(new f8((qec) qb9Var, n8bVar, (byte) 7));
        }
        return n8bVar;
    }
}
