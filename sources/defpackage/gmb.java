package defpackage;

import android.content.Context;
import android.view.View;
public final class gmb extends xrc {
    public static final int b = 0;

    static {
        xrc.h(new xrc());
    }

    @Override
    public final void a(un9 un9Var, View view, yrc yrcVar) {
        boolean z;
        hmb hmbVar = (hmb) view;
        boolean z2 = false;
        if (yrcVar != null && yrcVar.e) {
            z = true;
        } else {
            z = false;
        }
        hmbVar.b(z, true);
        if ((un9Var instanceof ptc) && ((ptc) un9Var).n3) {
            z2 = true;
        }
        hmbVar.c(z2);
    }

    @Override
    public final void b(android.view.View r4, defpackage.yrc r5, boolean r6, defpackage.jtc r7, defpackage.ptc r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gmb.b(android.view.View, yrc, boolean, jtc, ptc):void");
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        hmb hmbVar = new hmb(context, 1);
        if (un9Var instanceof ptc) {
            hmbVar.setOnReorderButtonTouchListener(new h8((ptc) un9Var, hmbVar, (byte) 7));
        }
        return hmbVar;
    }
}
