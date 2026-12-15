package defpackage;

import android.content.Context;
import android.view.View;
public final class jdb extends yhc {
    public static final int b = 0;

    static {
        yhc.h(new yhc());
    }

    @Override
    public final void a(ag9 ag9Var, View view, zhc zhcVar) {
        boolean z;
        kdb kdbVar = (kdb) view;
        boolean z2 = false;
        if (zhcVar != null && zhcVar.e) {
            z = true;
        } else {
            z = false;
        }
        kdbVar.b(z, true);
        if ((ag9Var instanceof pjc) && ((pjc) ag9Var).l3) {
            z2 = true;
        }
        kdbVar.c(z2);
    }

    @Override
    public final void b(android.view.View r4, defpackage.zhc r5, boolean r6, defpackage.kjc r7, defpackage.pjc r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jdb.b(android.view.View, zhc, boolean, kjc, pjc):void");
    }

    @Override
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        kdb kdbVar = new kdb(context, 1);
        if (ag9Var instanceof pjc) {
            kdbVar.setOnReorderButtonTouchListener(new h8((pjc) ag9Var, kdbVar, (byte) 7));
        }
        return kdbVar;
    }
}
