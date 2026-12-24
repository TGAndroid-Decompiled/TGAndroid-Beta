package defpackage;

import android.content.Context;
import android.view.View;
public final class p2b extends jmc {
    public final u2b Q;

    public p2b(u2b u2bVar, bi9 bi9Var, Context context, int i, ys8 ys8Var, k0c k0cVar) {
        super(bi9Var, context, i, 0, true, ys8Var, k0cVar);
        this.Q = u2bVar;
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
        super.t(cj9Var, i);
        View view = cj9Var.a;
        if (!(view instanceof s2b)) {
            return;
        }
        s2b s2bVar = (s2b) view;
        q2b q2bVar = s2bVar.w;
        boolean W0 = this.Q.W0(q2bVar);
        s2bVar.c.f(W0, false);
        s2bVar.r.a(W0, false);
        s2bVar.setOnClickListener(new b09(this, q2bVar, (byte) 19));
    }
}
