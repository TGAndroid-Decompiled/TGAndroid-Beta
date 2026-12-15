package defpackage;

import android.content.Context;
import android.view.View;
public final class pdb extends jic {
    public static final int b = 0;

    static {
        jic.h(new jic());
    }

    @Override
    public final void a(gg9 gg9Var, View view, kic kicVar) {
        boolean z;
        qdb qdbVar = (qdb) view;
        boolean z2 = false;
        if (kicVar != null && kicVar.e) {
            z = true;
        } else {
            z = false;
        }
        qdbVar.b(z, true);
        if ((gg9Var instanceof akc) && ((akc) gg9Var).l3) {
            z2 = true;
        }
        qdbVar.c(z2);
    }

    @Override
    public final void b(android.view.View r4, defpackage.kic r5, boolean r6, defpackage.vjc r7, defpackage.akc r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pdb.b(android.view.View, kic, boolean, vjc, akc):void");
    }

    @Override
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        qdb qdbVar = new qdb(context, 1);
        if (gg9Var instanceof akc) {
            qdbVar.setOnReorderButtonTouchListener(new h8((akc) gg9Var, qdbVar, (byte) 7));
        }
        return qdbVar;
    }
}
