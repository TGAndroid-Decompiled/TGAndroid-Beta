package defpackage;

import android.content.Context;
import android.view.View;
public final class av9 extends yhc {
    public static final int b = 0;

    static {
        yhc.h(new yhc());
    }

    @Override
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        ((cv9) view).d((wl0) zhcVar.H, (zu9) zhcVar.I, zhcVar.s);
    }

    @Override
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        cv9 cv9Var = new cv9(context, rxbVar);
        cv9Var.setBackground(new mp9(vxb.u0(vxb.X5, rxbVar)));
        return cv9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
