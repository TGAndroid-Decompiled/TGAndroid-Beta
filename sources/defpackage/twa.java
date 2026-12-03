package defpackage;

import android.content.Context;
import android.view.View;
public final class twa extends lfc {
    public final ywa Q;

    public twa(ywa ywaVar, mc9 mc9Var, Context context, int i, rn8 rn8Var, stb stbVar) {
        super(mc9Var, context, i, 0, true, rn8Var, stbVar);
        this.Q = ywaVar;
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        super.t(pd9Var, i);
        View view = pd9Var.a;
        if (!(view instanceof wwa)) {
            return;
        }
        wwa wwaVar = (wwa) view;
        uwa uwaVar = wwaVar.w;
        boolean V0 = this.Q.V0(uwaVar);
        wwaVar.c.f(V0, false);
        wwaVar.r.a(V0, false);
        wwaVar.setOnClickListener(new w29(this, uwaVar, (byte) 17));
    }
}
