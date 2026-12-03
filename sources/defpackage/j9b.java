package defpackage;

import android.content.Context;
import android.view.View;
public final class j9b extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    @Override
    public final void a(mc9 mc9Var, View view, cec cecVar) {
        boolean z;
        k9b k9bVar = (k9b) view;
        boolean z2 = false;
        if (cecVar != null && cecVar.e) {
            z = true;
        } else {
            z = false;
        }
        k9bVar.b(z, true);
        if ((mc9Var instanceof qfc) && ((qfc) mc9Var).k3) {
            z2 = true;
        }
        k9bVar.c(z2);
    }

    @Override
    public final void b(android.view.View r4, defpackage.cec r5, boolean r6, defpackage.lfc r7, defpackage.qfc r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j9b.b(android.view.View, cec, boolean, lfc, qfc):void");
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        k9b k9bVar = new k9b(context, 1);
        if (mc9Var instanceof qfc) {
            k9bVar.setOnReorderButtonTouchListener(new f8((qfc) mc9Var, k9bVar, (byte) 7));
        }
        return k9bVar;
    }
}
