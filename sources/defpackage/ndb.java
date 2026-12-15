package defpackage;

import android.content.Context;
import android.view.View;
public final class ndb extends hic {
    public static final int b = 0;

    static {
        hic.h(new hic());
    }

    @Override
    public final void a(eg9 eg9Var, View view, iic iicVar) {
        boolean z;
        odb odbVar = (odb) view;
        boolean z2 = false;
        if (iicVar != null && iicVar.e) {
            z = true;
        } else {
            z = false;
        }
        odbVar.b(z, true);
        if ((eg9Var instanceof yjc) && ((yjc) eg9Var).l3) {
            z2 = true;
        }
        odbVar.c(z2);
    }

    @Override
    public final void b(android.view.View r4, defpackage.iic r5, boolean r6, defpackage.tjc r7, defpackage.yjc r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ndb.b(android.view.View, iic, boolean, tjc, yjc):void");
    }

    @Override
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        odb odbVar = new odb(context, 1);
        if (eg9Var instanceof yjc) {
            odbVar.setOnReorderButtonTouchListener(new h8((yjc) eg9Var, odbVar, (byte) 7));
        }
        return odbVar;
    }
}
