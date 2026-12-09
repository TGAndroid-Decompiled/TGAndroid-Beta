package defpackage;

import android.content.Context;
import android.view.View;
public final class tm9 extends rgc {
    public static final int b = 0;

    static {
        rgc.h(new rgc());
    }

    @Override
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        ((um9) view).i((vl0) sgcVar.H, (dq9) sgcVar.I);
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        um9 um9Var = new um9(i, iwbVar, context);
        um9Var.setBackground(new po9(nwb.w0(nwb.d6, iwbVar)));
        return um9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
