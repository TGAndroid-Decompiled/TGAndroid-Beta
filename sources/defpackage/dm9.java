package defpackage;

import android.content.Context;
import android.view.View;
public final class dm9 extends dbc {
    public static final int b = 0;

    static {
        dbc.h(new dbc());
    }

    @Override
    public final void b(android.view.View r1, defpackage.ebc r2, boolean r3, defpackage.ncc r4, defpackage.scc r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dm9.b(android.view.View, ebc, boolean, ncc, scc):void");
    }

    @Override
    public final boolean c(ebc ebcVar, ebc ebcVar2) {
        if (ebcVar.d == ebcVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        em9 em9Var = new em9(context, wqbVar);
        em9Var.setBackground(new nj9(brb.v0(brb.d6, wqbVar)));
        return em9Var;
    }

    @Override
    public final boolean e(ebc ebcVar, ebc ebcVar2) {
        if (ebcVar.d == ebcVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
