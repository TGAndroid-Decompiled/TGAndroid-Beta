package defpackage;

import android.content.Context;
import android.view.View;
public final class n44 extends bdc {
    public static final int b = 0;

    static {
        bdc.h(new bdc());
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        o44 o44Var = (o44) view;
        o44Var.n = (phc) cdcVar.H;
        o44Var.r = cdcVar;
        o44Var.b(cdcVar.A, false);
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        return new o44(context, vsbVar);
    }
}
