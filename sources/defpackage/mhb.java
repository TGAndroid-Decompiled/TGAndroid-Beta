package defpackage;

import android.content.Context;
import android.view.View;
public final class mhb extends yhc {
    public static final int c = 0;
    public it2 b;

    static {
        yhc.h(new yhc());
    }

    @Override
    public final void a(ag9 ag9Var, View view, zhc zhcVar) {
        boolean z;
        qsa qsaVar = (qsa) view;
        if (zhcVar != null && zhcVar.h) {
            z = true;
        } else {
            z = false;
        }
        qsaVar.l(z, false);
    }

    @Override
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        qsa qsaVar = (qsa) view;
        qsaVar.k(zhcVar.w, (xa7) zhcVar.H, false);
        qsaVar.i(zhcVar.e, false);
        qsaVar.l(zhcVar.h, false);
    }

    @Override
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        if (this.b == null) {
            this.b = new it2(context, rxbVar);
        }
        qsa qsaVar = new qsa(context, this.b, i);
        qsaVar.x0 = true;
        qsaVar.e0 = true;
        return qsaVar;
    }

    @Override
    public final boolean e(zhc zhcVar, zhc zhcVar2) {
        if (zhcVar.r == zhcVar2.r && zhcVar.e == zhcVar2.e && zhcVar.C == zhcVar2.C) {
            return true;
        }
        return false;
    }
}
