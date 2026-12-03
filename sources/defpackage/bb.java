package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class bb extends aec {
    public static final int b = 0;

    static {
        aec.h(new aec());
    }

    @Override
    public final void b(android.view.View r27, defpackage.bec r28, boolean r29, defpackage.kfc r30, defpackage.pfc r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bb.b(android.view.View, bec, boolean, kfc, pfc):void");
    }

    @Override
    public final boolean c(bec becVar, bec becVar2) {
        if (becVar.I == becVar2.I && TextUtils.equals(becVar.n, becVar2.n)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new cb(context, rtbVar);
    }

    @Override
    public final boolean e(bec becVar, bec becVar2) {
        if (becVar.I == becVar2.I && TextUtils.isEmpty(becVar.n) == TextUtils.isEmpty(becVar2.n)) {
            return true;
        }
        return false;
    }
}
