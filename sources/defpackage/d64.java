package defpackage;

import android.content.Context;
import android.view.View;
public final class d64 extends yhc {
    public static final int b = 0;

    static {
        yhc.h(new yhc());
    }

    @Override
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        e64 e64Var = (e64) view;
        e64Var.n = (qmc) zhcVar.H;
        e64Var.r = zhcVar;
        e64Var.b(zhcVar.A, false);
    }

    @Override
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new e64(context, rxbVar);
    }
}
