package defpackage;

import android.content.Context;
import android.view.View;
public final class l6b extends dbc {
    public static final int b = 0;

    static {
        dbc.h(new dbc());
    }

    @Override
    public final void a(u99 u99Var, View view, ebc ebcVar) {
        boolean z;
        m6b m6bVar = (m6b) view;
        boolean z2 = false;
        if (ebcVar != null && ebcVar.e) {
            z = true;
        } else {
            z = false;
        }
        m6bVar.b(z, true);
        if ((u99Var instanceof scc) && ((scc) u99Var).k3) {
            z2 = true;
        }
        m6bVar.c(z2);
    }

    @Override
    public final void b(android.view.View r4, defpackage.ebc r5, boolean r6, defpackage.ncc r7, defpackage.scc r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l6b.b(android.view.View, ebc, boolean, ncc, scc):void");
    }

    @Override
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        m6b m6bVar = new m6b(context, 1);
        if (u99Var instanceof scc) {
            m6bVar.setOnReorderButtonTouchListener(new f8((scc) u99Var, m6bVar, (byte) 7));
        }
        return m6bVar;
    }
}
