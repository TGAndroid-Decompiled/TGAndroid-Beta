package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class eb extends xkc {
    public static final int b = 0;

    static {
        xkc.h(new xkc());
    }

    @Override
    public final void b(android.view.View r27, defpackage.ykc r28, boolean r29, defpackage.jmc r30, defpackage.pmc r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eb.b(android.view.View, ykc, boolean, jmc, pmc):void");
    }

    @Override
    public final boolean c(ykc ykcVar, ykc ykcVar2) {
        if (ykcVar.I == ykcVar2.I && TextUtils.equals(ykcVar.n, ykcVar2.n)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new fb(context, k0cVar);
    }

    @Override
    public final boolean e(ykc ykcVar, ykc ykcVar2) {
        if (ykcVar.I == ykcVar2.I && TextUtils.isEmpty(ykcVar.n) == TextUtils.isEmpty(ykcVar2.n)) {
            return true;
        }
        return false;
    }
}
