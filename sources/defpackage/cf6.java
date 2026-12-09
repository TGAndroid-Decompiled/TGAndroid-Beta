package defpackage;

import android.content.Context;
import android.view.View;
public final class cf6 extends rgc {
    public static final int b = 0;

    static {
        rgc.h(new rgc());
    }

    @Override
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        ((df6) view).set((if6) sgcVar.H);
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        df6 df6Var = new df6(i, context, false);
        df6Var.setLayoutParams(new uf9(-2, -2));
        return df6Var;
    }

    @Override
    public final boolean e(sgc sgcVar, sgc sgcVar2) {
        if (sgcVar.H == sgcVar2.H) {
            return true;
        }
        return false;
    }
}
