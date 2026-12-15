package defpackage;

import android.content.Context;
import android.view.View;
public final class lo9 extends yhc {
    public static final int b = 0;

    static {
        yhc.h(new yhc());
    }

    @Override
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        mo9 mo9Var = (mo9) view;
        wl0 wl0Var = (wl0) zhcVar.H;
        mo9Var.a = wl0Var;
        mo9Var.w = (fq9) zhcVar.I;
        mo9Var.x = fi6.a0;
        mo9Var.c(wl0Var);
    }

    @Override
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new mo9(context, rxbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
