package defpackage;

import android.content.Context;
import android.view.View;
public final class jdb extends u6f {
    public static final int b = 0;

    static {
        u6f.h(new u6f());
    }

    @Override
    public final void a(ch9 ch9Var, View view, v6f v6fVar) {
        boolean z;
        kdb kdbVar = (kdb) view;
        boolean z2 = false;
        if (v6fVar != null && v6fVar.e) {
            z = true;
        } else {
            z = false;
        }
        kdbVar.b(z, true);
        if ((ch9Var instanceof l8f) && ((l8f) ch9Var).n3) {
            z2 = true;
        }
        kdbVar.c(z2);
    }

    @Override
    public final void b(android.view.View r4, defpackage.v6f r5, boolean r6, defpackage.f8f r7, defpackage.l8f r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jdb.b(android.view.View, v6f, boolean, f8f, l8f):void");
    }

    @Override
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        kdb kdbVar = new kdb(context, 1);
        if (ch9Var instanceof l8f) {
            kdbVar.setOnReorderButtonTouchListener(new f8((l8f) ch9Var, kdbVar, (byte) 7));
        }
        return kdbVar;
    }
}
