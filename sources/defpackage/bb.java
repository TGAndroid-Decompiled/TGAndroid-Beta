package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class bb extends dbc {
    public static final int b = 0;

    static {
        dbc.h(new dbc());
    }

    @Override
    public final void b(android.view.View r27, defpackage.ebc r28, boolean r29, defpackage.ncc r30, defpackage.scc r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bb.b(android.view.View, ebc, boolean, ncc, scc):void");
    }

    @Override
    public final boolean c(ebc ebcVar, ebc ebcVar2) {
        if (ebcVar.I == ebcVar2.I && TextUtils.equals(ebcVar.n, ebcVar2.n)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new cb(context, wqbVar);
    }

    @Override
    public final boolean e(ebc ebcVar, ebc ebcVar2) {
        if (ebcVar.I == ebcVar2.I && TextUtils.isEmpty(ebcVar.n) == TextUtils.isEmpty(ebcVar2.n)) {
            return true;
        }
        return false;
    }
}
