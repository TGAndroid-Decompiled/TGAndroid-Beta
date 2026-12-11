package defpackage;

import android.content.Context;
import android.view.View;
public final class fza extends rhc {
    public final kza Q;

    public fza(kza kzaVar, ye9 ye9Var, Context context, int i, cq8 cq8Var, ewb ewbVar) {
        super(ye9Var, context, i, 0, true, cq8Var, ewbVar);
        this.Q = kzaVar;
    }

    @Override
    public final void t(zf9 zf9Var, int i) {
        super.t(zf9Var, i);
        View view = zf9Var.a;
        if (!(view instanceof iza)) {
            return;
        }
        iza izaVar = (iza) view;
        gza gzaVar = izaVar.w;
        boolean V0 = this.Q.V0(gzaVar);
        izaVar.c.g(V0, false);
        izaVar.r.a(V0, false);
        izaVar.setOnClickListener(new gx8(this, gzaVar, (byte) 19));
    }
}
