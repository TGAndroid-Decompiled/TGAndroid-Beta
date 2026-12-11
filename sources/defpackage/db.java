package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class db extends fgc {
    public static final int b = 0;

    static {
        fgc.h(new fgc());
    }

    @Override
    public final void b(android.view.View r27, defpackage.ggc r28, boolean r29, defpackage.rhc r30, defpackage.whc r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.db.b(android.view.View, ggc, boolean, rhc, whc):void");
    }

    @Override
    public final boolean c(ggc ggcVar, ggc ggcVar2) {
        if (ggcVar.I == ggcVar2.I && TextUtils.equals(ggcVar.n, ggcVar2.n)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new eb(context, ewbVar);
    }

    @Override
    public final boolean e(ggc ggcVar, ggc ggcVar2) {
        if (ggcVar.I == ggcVar2.I && TextUtils.isEmpty(ggcVar.n) == TextUtils.isEmpty(ggcVar2.n)) {
            return true;
        }
        return false;
    }
}
