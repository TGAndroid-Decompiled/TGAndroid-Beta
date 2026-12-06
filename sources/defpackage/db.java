package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class db extends xfc {
    public static final int b = 0;

    static {
        xfc.h(new xfc());
    }

    @Override
    public final void b(android.view.View r27, defpackage.yfc r28, boolean r29, defpackage.hhc r30, defpackage.mhc r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.db.b(android.view.View, yfc, boolean, hhc, mhc):void");
    }

    @Override
    public final boolean c(yfc yfcVar, yfc yfcVar2) {
        if (yfcVar.I == yfcVar2.I && TextUtils.equals(yfcVar.n, yfcVar2.n)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new eb(context, nvbVar);
    }

    @Override
    public final boolean e(yfc yfcVar, yfc yfcVar2) {
        if (yfcVar.I == yfcVar2.I && TextUtils.isEmpty(yfcVar.n) == TextUtils.isEmpty(yfcVar2.n)) {
            return true;
        }
        return false;
    }
}
