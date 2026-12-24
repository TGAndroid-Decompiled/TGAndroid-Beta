package defpackage;

import android.content.Context;
import android.view.View;
public final class kfb extends xkc {
    public static final int b = 0;

    static {
        xkc.h(new xkc());
    }

    @Override
    public final void a(bi9 bi9Var, View view, ykc ykcVar) {
        boolean z;
        lfb lfbVar = (lfb) view;
        boolean z2 = false;
        if (ykcVar != null && ykcVar.e) {
            z = true;
        } else {
            z = false;
        }
        lfbVar.b(z, true);
        if ((bi9Var instanceof pmc) && ((pmc) bi9Var).k3) {
            z2 = true;
        }
        lfbVar.c(z2);
    }

    @Override
    public final void b(android.view.View r4, defpackage.ykc r5, boolean r6, defpackage.jmc r7, defpackage.pmc r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kfb.b(android.view.View, ykc, boolean, jmc, pmc):void");
    }

    @Override
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        lfb lfbVar = new lfb(context, 1);
        if (bi9Var instanceof pmc) {
            lfbVar.setOnReorderButtonTouchListener(new h8((pmc) bi9Var, lfbVar, (byte) 7));
        }
        return lfbVar;
    }
}
