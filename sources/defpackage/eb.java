package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class eb extends hic {
    public static final int b = 0;

    static {
        hic.h(new hic());
    }

    @Override
    public final void b(android.view.View r27, defpackage.iic r28, boolean r29, defpackage.tjc r30, defpackage.yjc r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eb.b(android.view.View, iic, boolean, tjc, yjc):void");
    }

    @Override
    public final boolean c(iic iicVar, iic iicVar2) {
        if (iicVar.I == iicVar2.I && TextUtils.equals(iicVar.n, iicVar2.n)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new fb(context, aybVar);
    }

    @Override
    public final boolean e(iic iicVar, iic iicVar2) {
        if (iicVar.I == iicVar2.I && TextUtils.isEmpty(iicVar.n) == TextUtils.isEmpty(iicVar2.n)) {
            return true;
        }
        return false;
    }
}
