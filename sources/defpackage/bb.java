package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class bb extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    @Override
    public final void b(android.view.View r27, defpackage.cec r28, boolean r29, defpackage.lfc r30, defpackage.qfc r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bb.b(android.view.View, cec, boolean, lfc, qfc):void");
    }

    @Override
    public final boolean c(cec cecVar, cec cecVar2) {
        if (cecVar.I == cecVar2.I && TextUtils.equals(cecVar.n, cecVar2.n)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new cb(context, stbVar);
    }

    @Override
    public final boolean e(cec cecVar, cec cecVar2) {
        if (cecVar.I == cecVar2.I && TextUtils.isEmpty(cecVar.n) == TextUtils.isEmpty(cecVar2.n)) {
            return true;
        }
        return false;
    }
}
