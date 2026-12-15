package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class eb extends fic {
    public static final int b = 0;

    static {
        fic.h(new fic());
    }

    @Override
    public final void b(android.view.View r27, defpackage.gic r28, boolean r29, defpackage.rjc r30, defpackage.wjc r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eb.b(android.view.View, gic, boolean, rjc, wjc):void");
    }

    @Override
    public final boolean c(gic gicVar, gic gicVar2) {
        if (gicVar.I == gicVar2.I && TextUtils.equals(gicVar.n, gicVar2.n)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new fb(context, yxbVar);
    }

    @Override
    public final boolean e(gic gicVar, gic gicVar2) {
        if (gicVar.I == gicVar2.I && TextUtils.isEmpty(gicVar.n) == TextUtils.isEmpty(gicVar2.n)) {
            return true;
        }
        return false;
    }
}
