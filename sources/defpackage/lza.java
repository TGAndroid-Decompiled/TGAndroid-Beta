package defpackage;

import android.content.Context;
import android.view.View;
public final class lza extends bic {
    public final qza Q;

    public lza(qza qzaVar, hf9 hf9Var, Context context, int i, mq8 mq8Var, iwb iwbVar) {
        super(hf9Var, context, i, 0, true, mq8Var, iwbVar);
        this.Q = qzaVar;
    }

    @Override
    public final void t(ig9 ig9Var, int i) {
        super.t(ig9Var, i);
        View view = ig9Var.a;
        if (!(view instanceof oza)) {
            return;
        }
        oza ozaVar = (oza) view;
        mza mzaVar = ozaVar.w;
        boolean V0 = this.Q.V0(mzaVar);
        ozaVar.c.g(V0, false);
        ozaVar.r.a(V0, false);
        ozaVar.setOnClickListener(new px8(this, mzaVar, (byte) 20));
    }
}
