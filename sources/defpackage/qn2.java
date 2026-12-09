package defpackage;

import android.content.Context;
import android.view.View;
public final class qn2 extends rgc {
    public static final int b = 0;

    static {
        rgc.h(new rgc());
    }

    @Override
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        view.requestLayout();
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        rn2 rn2Var = new rn2(context, iwbVar, (byte) 0);
        rn2Var.setIsSingleCell(true);
        rn2Var.setViewType(35);
        return rn2Var;
    }

    @Override
    public final boolean e(sgc sgcVar, sgc sgcVar2) {
        if (sgcVar.d == sgcVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
