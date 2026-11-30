package defpackage;

import android.content.Context;
import android.view.View;
public final class nta extends ccc {
    public final sta Q;

    public nta(sta staVar, l99 l99Var, Context context, int i, jl8 jl8Var, kqb kqbVar) {
        super(l99Var, context, i, 0, true, jl8Var, kqbVar);
        this.Q = staVar;
    }

    @Override
    public final void t(na9 na9Var, int i) {
        super.t(na9Var, i);
        View view = na9Var.a;
        if (!(view instanceof qta)) {
            return;
        }
        qta qtaVar = (qta) view;
        ota otaVar = qtaVar.w;
        boolean b1 = this.Q.b1(otaVar);
        qtaVar.c.f(b1, false);
        qtaVar.r.a(b1, false);
        qtaVar.setOnClickListener(new sz8(this, otaVar, (byte) 16));
    }
}
