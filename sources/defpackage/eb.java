package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class eb extends zef {
    public static final int b = 0;

    static {
        zef.h(new zef());
    }

    @Override
    public final void b(android.view.View r27, defpackage.aff r28, boolean r29, defpackage.kgf r30, defpackage.pgf r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eb.b(android.view.View, aff, boolean, kgf, pgf):void");
    }

    @Override
    public final boolean c(aff affVar, aff affVar2) {
        if (affVar.I == affVar2.I && TextUtils.equals(affVar.n, affVar2.n)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new fb(context, wueVar);
    }

    @Override
    public final boolean e(aff affVar, aff affVar2) {
        if (affVar.I == affVar2.I && TextUtils.isEmpty(affVar.n) == TextUtils.isEmpty(affVar2.n)) {
            return true;
        }
        return false;
    }
}
