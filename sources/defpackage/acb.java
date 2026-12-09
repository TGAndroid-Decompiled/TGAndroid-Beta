package defpackage;

import android.content.Context;
import android.view.View;
public final class acb extends rgc {
    public static final int b = 0;

    static {
        rgc.h(new rgc());
    }

    @Override
    public final void a(hf9 hf9Var, View view, sgc sgcVar) {
        boolean z;
        bcb bcbVar = (bcb) view;
        boolean z2 = false;
        if (sgcVar != null && sgcVar.e) {
            z = true;
        } else {
            z = false;
        }
        bcbVar.b(z, true);
        if ((hf9Var instanceof gic) && ((gic) hf9Var).l3) {
            z2 = true;
        }
        bcbVar.c(z2);
    }

    @Override
    public final void b(android.view.View r4, defpackage.sgc r5, boolean r6, defpackage.bic r7, defpackage.gic r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.acb.b(android.view.View, sgc, boolean, bic, gic):void");
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        bcb bcbVar = new bcb(context, 1);
        if (hf9Var instanceof gic) {
            bcbVar.setOnReorderButtonTouchListener(new h8((gic) hf9Var, bcbVar, (byte) 7));
        }
        return bcbVar;
    }
}
