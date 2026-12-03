package defpackage;

import android.content.Context;
import android.view.View;
public final class i9b extends aec {
    public static final int b = 0;

    static {
        aec.h(new aec());
    }

    @Override
    public final void a(lc9 lc9Var, View view, bec becVar) {
        boolean z;
        j9b j9bVar = (j9b) view;
        boolean z2 = false;
        if (becVar != null && becVar.e) {
            z = true;
        } else {
            z = false;
        }
        j9bVar.b(z, true);
        if ((lc9Var instanceof pfc) && ((pfc) lc9Var).k3) {
            z2 = true;
        }
        j9bVar.c(z2);
    }

    @Override
    public final void b(android.view.View r4, defpackage.bec r5, boolean r6, defpackage.kfc r7, defpackage.pfc r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i9b.b(android.view.View, bec, boolean, kfc, pfc):void");
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        j9b j9bVar = new j9b(context, 1);
        if (lc9Var instanceof pfc) {
            j9bVar.setOnReorderButtonTouchListener(new f8((pfc) lc9Var, j9bVar, (byte) 7));
        }
        return j9bVar;
    }
}
