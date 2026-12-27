package defpackage;

import android.content.Context;
import android.view.View;
public final class dab extends wde {
    public final iab T;

    public dab(iab iabVar, oo9 oo9Var, Context context, int i, hz8 hz8Var, krd krdVar) {
        super(oo9Var, context, i, 0, true, hz8Var, krdVar);
        this.T = iabVar;
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        super.t(pp9Var, i);
        View view = pp9Var.a;
        if (!(view instanceof gab)) {
            return;
        }
        gab gabVar = (gab) view;
        eab eabVar = gabVar.w;
        boolean W0 = this.T.W0(eabVar);
        gabVar.c.f(W0, false);
        gabVar.r.a(W0, false);
        gabVar.setOnClickListener(new n69(this, eabVar, (byte) 19));
    }
}
