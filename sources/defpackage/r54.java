package defpackage;

import android.content.Context;
import android.view.View;
public final class r54 extends rgc {
    public static final int b = 0;

    static {
        rgc.h(new rgc());
    }

    @Override
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        s54 s54Var = (s54) view;
        s54Var.n = (glc) sgcVar.H;
        s54Var.r = sgcVar;
        s54Var.b(sgcVar.A, false);
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new s54(context, iwbVar);
    }
}
