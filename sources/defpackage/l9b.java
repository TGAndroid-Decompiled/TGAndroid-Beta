package defpackage;

import android.content.Context;
import android.view.View;
public final class l9b extends jtc {
    public final q9b T;

    public l9b(q9b q9bVar, un9 un9Var, Context context, int i, my8 my8Var, z6c z6cVar) {
        super(un9Var, context, i, 0, true, my8Var, z6cVar);
        this.T = q9bVar;
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        super.t(vo9Var, i);
        View view = vo9Var.a;
        if (!(view instanceof o9b)) {
            return;
        }
        o9b o9bVar = (o9b) view;
        m9b m9bVar = o9bVar.w;
        boolean W0 = this.T.W0(m9bVar);
        o9bVar.c.f(W0, false);
        o9bVar.r.a(W0, false);
        o9bVar.setOnClickListener(new t59(this, m9bVar, (byte) 19));
    }
}
