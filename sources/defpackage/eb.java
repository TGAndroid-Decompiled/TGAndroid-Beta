package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class eb extends kce {
    public static final int b = 0;

    static {
        kce.h(new kce());
    }

    @Override
    public final void b(android.view.View r27, defpackage.lce r28, boolean r29, defpackage.wde r30, defpackage.cee r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eb.b(android.view.View, lce, boolean, wde, cee):void");
    }

    @Override
    public final boolean c(lce lceVar, lce lceVar2) {
        if (lceVar.I == lceVar2.I && TextUtils.equals(lceVar.n, lceVar2.n)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new fb(context, krdVar);
    }

    @Override
    public final boolean e(lce lceVar, lce lceVar2) {
        if (lceVar.I == lceVar2.I && TextUtils.isEmpty(lceVar.n) == TextUtils.isEmpty(lceVar2.n)) {
            return true;
        }
        return false;
    }
}
