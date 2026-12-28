package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class cb extends c3f {
    public static final int b = 0;

    static {
        c3f.h(new c3f());
    }

    @Override
    public final void b(android.view.View r27, defpackage.d3f r28, boolean r29, defpackage.o4f r30, defpackage.t4f r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cb.b(android.view.View, d3f, boolean, o4f, t4f):void");
    }

    @Override
    public final boolean c(d3f d3fVar, d3f d3fVar2) {
        if (d3fVar.I == d3fVar2.I && TextUtils.equals(d3fVar.n, d3fVar2.n)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new db(context, wieVar);
    }

    @Override
    public final boolean e(d3f d3fVar, d3f d3fVar2) {
        if (d3fVar.I == d3fVar2.I && TextUtils.isEmpty(d3fVar.n) == TextUtils.isEmpty(d3fVar2.n)) {
            return true;
        }
        return false;
    }
}
