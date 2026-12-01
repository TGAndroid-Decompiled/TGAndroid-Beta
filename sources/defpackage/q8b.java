package defpackage;

import android.content.Context;
import android.view.View;
public final class q8b extends gdc {
    public static final int b = 0;

    static {
        gdc.h(new gdc());
    }

    @Override
    public final void a(ub9 ub9Var, View view, hdc hdcVar) {
        boolean z;
        r8b r8bVar = (r8b) view;
        boolean z2 = false;
        if (hdcVar != null && hdcVar.e) {
            z = true;
        } else {
            z = false;
        }
        r8bVar.b(z, true);
        if ((ub9Var instanceof vec) && ((vec) ub9Var).k3) {
            z2 = true;
        }
        r8bVar.c(z2);
    }

    @Override
    public final void b(android.view.View r4, defpackage.hdc r5, boolean r6, defpackage.qec r7, defpackage.vec r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q8b.b(android.view.View, hdc, boolean, qec, vec):void");
    }

    @Override
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        r8b r8bVar = new r8b(context, 1);
        if (ub9Var instanceof vec) {
            r8bVar.setOnReorderButtonTouchListener(new f8((vec) ub9Var, r8bVar, (byte) 7));
        }
        return r8bVar;
    }
}
