package defpackage;

import android.content.Context;
import android.view.View;
public final class kp7 extends rgc {
    public static final int b = 0;

    static {
        rgc.h(new rgc());
    }

    @Override
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        lp7 lp7Var = (lp7) view;
        lp7Var.a(sgcVar.d, sgcVar.A, (pgb) sgcVar.H);
        lp7Var.b(sgcVar.e, false);
        boolean z2 = sgcVar.f;
        if (lp7Var.h != z2) {
            lp7Var.h = z2;
            lp7Var.G.a(z2);
            lp7Var.invalidate();
        }
        lp7Var.setOnCheckboxClick(sgcVar.E);
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new lp7(context, iwbVar);
    }
}
