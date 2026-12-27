package defpackage;

import android.content.Context;
import android.view.View;
public final class fx7 extends kce {
    public static final int b = 0;

    static {
        kce.h(new kce());
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        gx7 gx7Var = (gx7) view;
        gx7Var.a(lceVar.d, lceVar.A, (urb) lceVar.H);
        gx7Var.b(lceVar.e, false);
        boolean z2 = lceVar.f;
        if (gx7Var.h != z2) {
            gx7Var.h = z2;
            gx7Var.J.a(z2);
            gx7Var.invalidate();
        }
        gx7Var.setOnCheckboxClick(lceVar.E);
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new gx7(context, krdVar);
    }
}
