package defpackage;

import android.content.Context;
import android.view.View;
public final class s0b extends rjc {
    public final x0b Q;

    public s0b(x0b x0bVar, dg9 dg9Var, Context context, int i, fr8 fr8Var, yxb yxbVar) {
        super(dg9Var, context, i, 0, true, fr8Var, yxbVar);
        this.Q = x0bVar;
    }

    @Override
    public final void t(eh9 eh9Var, int i) {
        super.t(eh9Var, i);
        View view = eh9Var.a;
        if (!(view instanceof v0b)) {
            return;
        }
        v0b v0bVar = (v0b) view;
        t0b t0bVar = v0bVar.w;
        boolean V0 = this.Q.V0(t0bVar);
        v0bVar.c.g(V0, false);
        v0bVar.r.a(V0, false);
        v0bVar.setOnClickListener(new ky8(this, t0bVar, (byte) 19));
    }
}
