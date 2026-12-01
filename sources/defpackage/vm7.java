package defpackage;

import android.content.Context;
import android.view.View;
public final class vm7 extends bdc {
    public static final int b = 0;

    static {
        bdc.h(new bdc());
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        wm7 wm7Var = (wm7) view;
        wm7Var.a(cdcVar.d, cdcVar.A, (zcb) cdcVar.H);
        wm7Var.b(cdcVar.e, false);
        boolean z2 = cdcVar.f;
        if (wm7Var.h != z2) {
            wm7Var.h = z2;
            wm7Var.G.a(z2);
            wm7Var.invalidate();
        }
        wm7Var.setOnCheckboxClick(cdcVar.E);
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        return new wm7(context, vsbVar);
    }
}
