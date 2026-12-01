package defpackage;

import android.content.Context;
import android.view.View;
public final class un9 extends bdc {
    public static final int b = 0;

    static {
        bdc.h(new bdc());
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        ((vn9) view).g((xk0) cdcVar.H, (tn9) cdcVar.I);
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        return new vn9(i, vsbVar, context);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
