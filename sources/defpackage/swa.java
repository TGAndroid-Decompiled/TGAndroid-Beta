package defpackage;

import android.content.Context;
import android.view.View;
public final class swa extends kfc {
    public final xwa Q;

    public swa(xwa xwaVar, lc9 lc9Var, Context context, int i, qn8 qn8Var, rtb rtbVar) {
        super(lc9Var, context, i, 0, true, qn8Var, rtbVar);
        this.Q = xwaVar;
    }

    @Override
    public final void t(od9 od9Var, int i) {
        super.t(od9Var, i);
        View view = od9Var.a;
        if (!(view instanceof vwa)) {
            return;
        }
        vwa vwaVar = (vwa) view;
        twa twaVar = vwaVar.w;
        boolean V0 = this.Q.V0(twaVar);
        vwaVar.c.f(V0, false);
        vwaVar.r.a(V0, false);
        vwaVar.setOnClickListener(new v29(this, twaVar, (byte) 17));
    }
}
