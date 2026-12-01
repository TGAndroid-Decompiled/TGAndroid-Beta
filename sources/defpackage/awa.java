package defpackage;

import android.content.Context;
import android.view.View;
public final class awa extends qec {
    public final fwa Q;

    public awa(fwa fwaVar, ub9 ub9Var, Context context, int i, cn8 cn8Var, atb atbVar) {
        super(ub9Var, context, i, 0, true, cn8Var, atbVar);
        this.Q = fwaVar;
    }

    @Override
    public final void t(zc9 zc9Var, int i) {
        super.t(zc9Var, i);
        View view = zc9Var.a;
        if (!(view instanceof dwa)) {
            return;
        }
        dwa dwaVar = (dwa) view;
        bwa bwaVar = dwaVar.w;
        boolean V0 = this.Q.V0(bwaVar);
        dwaVar.c.f(V0, false);
        dwaVar.r.a(V0, false);
        dwaVar.setOnClickListener(new f29(this, bwaVar, (byte) 17));
    }
}
