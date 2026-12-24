package defpackage;

import android.content.Context;
import android.view.View;
public final class br7 extends xkc {
    public static final int b = 0;

    static {
        xkc.h(new xkc());
    }

    @Override
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        cr7 cr7Var = (cr7) view;
        cr7Var.a(ykcVar.d, ykcVar.A, (hkb) ykcVar.H);
        cr7Var.b(ykcVar.e, false);
        boolean z2 = ykcVar.f;
        if (cr7Var.h != z2) {
            cr7Var.h = z2;
            cr7Var.G.a(z2);
            cr7Var.invalidate();
        }
        cr7Var.setOnCheckboxClick(ykcVar.E);
    }

    @Override
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new cr7(context, k0cVar);
    }
}
