package defpackage;

import android.content.Context;
import android.view.View;
public final class qc6 extends bdc {
    public static final int b = 0;

    static {
        bdc.h(new bdc());
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        ((rc6) view).set((tc6) cdcVar.H);
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        return new rc6(context);
    }

    @Override
    public final boolean e(cdc cdcVar, cdc cdcVar2) {
        if (cdcVar.H == cdcVar2.H) {
            return true;
        }
        return false;
    }
}
