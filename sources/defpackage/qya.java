package defpackage;

import android.content.Context;
import android.view.View;
public final class qya extends hhc {
    public final vya Q;

    public qya(vya vyaVar, ce9 ce9Var, Context context, int i, hp8 hp8Var, nvb nvbVar) {
        super(ce9Var, context, i, 0, true, hp8Var, nvbVar);
        this.Q = vyaVar;
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        super.t(ef9Var, i);
        View view = ef9Var.a;
        if (!(view instanceof tya)) {
            return;
        }
        tya tyaVar = (tya) view;
        rya ryaVar = tyaVar.w;
        boolean V0 = this.Q.V0(ryaVar);
        tyaVar.c.g(V0, false);
        tyaVar.r.a(V0, false);
        tyaVar.setOnClickListener(new x39(this, ryaVar, (byte) 18));
    }
}
