package defpackage;

import android.content.Context;
import android.view.View;
public final class kab extends suc {
    public final pab T;

    public kab(pab pabVar, uo9 uo9Var, Context context, int i, mz8 mz8Var, h8c h8cVar) {
        super(uo9Var, context, i, 0, true, mz8Var, h8cVar);
        this.T = pabVar;
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        super.t(vp9Var, i);
        View view = vp9Var.a;
        if (!(view instanceof nab)) {
            return;
        }
        nab nabVar = (nab) view;
        lab labVar = nabVar.w;
        boolean W0 = this.T.W0(labVar);
        nabVar.c.f(W0, false);
        nabVar.r.a(W0, false);
        nabVar.setOnClickListener(new s69(this, labVar, (byte) 19));
    }
}
