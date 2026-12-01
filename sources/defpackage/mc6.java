package defpackage;

import android.content.Context;
import android.view.View;
public final class mc6 extends bdc {
    public static final int b = 0;

    static {
        bdc.h(new bdc());
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        ((nc6) view).set((sc6) cdcVar.H);
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        nc6 nc6Var = new nc6(i, context, false);
        nc6Var.setLayoutParams(new hc9(-2, -2));
        return nc6Var;
    }

    @Override
    public final boolean e(cdc cdcVar, cdc cdcVar2) {
        if (cdcVar.H == cdcVar2.H) {
            return true;
        }
        return false;
    }
}
