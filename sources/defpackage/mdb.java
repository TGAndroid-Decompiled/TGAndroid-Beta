package defpackage;

import android.content.Context;
import android.view.View;
public final class mdb extends fic {
    public static final int b = 0;

    static {
        fic.h(new fic());
    }

    @Override
    public final void a(dg9 dg9Var, View view, gic gicVar) {
        boolean z;
        ndb ndbVar = (ndb) view;
        boolean z2 = false;
        if (gicVar != null && gicVar.e) {
            z = true;
        } else {
            z = false;
        }
        ndbVar.b(z, true);
        if ((dg9Var instanceof wjc) && ((wjc) dg9Var).l3) {
            z2 = true;
        }
        ndbVar.c(z2);
    }

    @Override
    public final void b(android.view.View r4, defpackage.gic r5, boolean r6, defpackage.rjc r7, defpackage.wjc r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mdb.b(android.view.View, gic, boolean, rjc, wjc):void");
    }

    @Override
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        ndb ndbVar = new ndb(context, 1);
        if (dg9Var instanceof wjc) {
            ndbVar.setOnReorderButtonTouchListener(new h8((wjc) dg9Var, ndbVar, (byte) 7));
        }
        return ndbVar;
    }
}
