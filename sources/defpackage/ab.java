package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class ab extends sac {
    public static final int b = 0;

    static {
        sac.h(new sac());
    }

    @Override
    public final void b(android.view.View r27, defpackage.tac r28, boolean r29, defpackage.ccc r30, defpackage.hcc r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ab.b(android.view.View, tac, boolean, ccc, hcc):void");
    }

    @Override
    public final boolean c(tac tacVar, tac tacVar2) {
        if (tacVar.I == tacVar2.I && TextUtils.equals(tacVar.n, tacVar2.n)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new bb(context, kqbVar);
    }

    @Override
    public final boolean e(tac tacVar, tac tacVar2) {
        if (tacVar.I == tacVar2.I && TextUtils.isEmpty(tacVar.n) == TextUtils.isEmpty(tacVar2.n)) {
            return true;
        }
        return false;
    }
}
