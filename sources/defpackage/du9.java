package defpackage;

import android.content.Context;
import android.view.View;
public final class du9 extends rgc {
    public static final int b = 0;

    static {
        rgc.h(new rgc());
    }

    @Override
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        ((fu9) view).d((vl0) sgcVar.H, (cu9) sgcVar.I, sgcVar.s);
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        fu9 fu9Var = new fu9(context, iwbVar);
        fu9Var.setBackground(new po9(nwb.w0(nwb.d6, iwbVar)));
        return fu9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
