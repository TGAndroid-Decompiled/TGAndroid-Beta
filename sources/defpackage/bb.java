package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class bb extends zbc {
    public static final int b = 0;

    static {
        zbc.h(new zbc());
    }

    @Override
    public final void b(android.view.View r27, defpackage.acc r28, boolean r29, defpackage.jdc r30, defpackage.odc r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bb.b(android.view.View, acc, boolean, jdc, odc):void");
    }

    @Override
    public final boolean c(acc accVar, acc accVar2) {
        if (accVar.I == accVar2.I && TextUtils.equals(accVar.n, accVar2.n)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new cb(context, trbVar);
    }

    @Override
    public final boolean e(acc accVar, acc accVar2) {
        if (accVar.I == accVar2.I && TextUtils.isEmpty(accVar.n) == TextUtils.isEmpty(accVar2.n)) {
            return true;
        }
        return false;
    }
}
