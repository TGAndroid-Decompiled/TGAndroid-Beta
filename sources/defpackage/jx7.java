package defpackage;

import android.content.Context;
import android.view.View;
public final class jx7 extends gtc {
    public static final int b = 0;

    static {
        gtc.h(new gtc());
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        kx7 kx7Var = (kx7) view;
        kx7Var.a(htcVar.d, htcVar.A, (bsb) htcVar.H);
        kx7Var.b(htcVar.e, false);
        boolean z2 = htcVar.f;
        if (kx7Var.h != z2) {
            kx7Var.h = z2;
            kx7Var.J.a(z2);
            kx7Var.invalidate();
        }
        kx7Var.setOnCheckboxClick(htcVar.E);
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new kx7(context, h8cVar);
    }
}
