package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class cb extends u6f {
    public static final int b = 0;

    static {
        u6f.h(new u6f());
    }

    @Override
    public final void b(android.view.View r27, defpackage.v6f r28, boolean r29, defpackage.f8f r30, defpackage.l8f r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cb.b(android.view.View, v6f, boolean, f8f, l8f):void");
    }

    @Override
    public final boolean c(v6f v6fVar, v6f v6fVar2) {
        if (v6fVar.I == v6fVar2.I && TextUtils.equals(v6fVar.n, v6fVar2.n)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new db(context, uleVar);
    }

    @Override
    public final boolean e(v6f v6fVar, v6f v6fVar2) {
        if (v6fVar.I == v6fVar2.I && TextUtils.isEmpty(v6fVar.n) == TextUtils.isEmpty(v6fVar2.n)) {
            return true;
        }
        return false;
    }
}
