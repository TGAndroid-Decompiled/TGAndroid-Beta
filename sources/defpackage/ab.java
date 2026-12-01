package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class ab extends bdc {
    public static final int b = 0;

    static {
        bdc.h(new bdc());
    }

    @Override
    public final void b(android.view.View r27, defpackage.cdc r28, boolean r29, defpackage.lec r30, defpackage.qec r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ab.b(android.view.View, cdc, boolean, lec, qec):void");
    }

    @Override
    public final boolean c(cdc cdcVar, cdc cdcVar2) {
        if (cdcVar.I == cdcVar2.I && TextUtils.equals(cdcVar.n, cdcVar2.n)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        return new bb(context, vsbVar);
    }

    @Override
    public final boolean e(cdc cdcVar, cdc cdcVar2) {
        if (cdcVar.I == cdcVar2.I && TextUtils.isEmpty(cdcVar.n) == TextUtils.isEmpty(cdcVar2.n)) {
            return true;
        }
        return false;
    }
}
