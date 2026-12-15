package defpackage;

import android.content.Context;
import android.view.View;
public final class on9 extends yhc {
    public static final int b = 0;

    static {
        yhc.h(new yhc());
    }

    @Override
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        ((pn9) view).h((wl0) zhcVar.H, (ar9) zhcVar.I);
    }

    @Override
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        pn9 pn9Var = new pn9(i, rxbVar, context);
        pn9Var.setBackground(new mp9(vxb.u0(vxb.X5, rxbVar)));
        return pn9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
