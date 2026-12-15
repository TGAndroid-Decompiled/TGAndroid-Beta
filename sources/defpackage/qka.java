package defpackage;

import android.content.Context;
import android.view.View;
public final class qka extends yhc {
    public static final int b = 0;

    static {
        yhc.h(new yhc());
    }

    @Override
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        ((rka) view).set(zhcVar.A);
    }

    @Override
    public final boolean c(zhc zhcVar, zhc zhcVar2) {
        if (zhcVar.A == zhcVar2.A) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new rka(context, rxbVar);
    }

    @Override
    public final boolean e(zhc zhcVar, zhc zhcVar2) {
        if (zhcVar.d == zhcVar2.d) {
            return true;
        }
        return false;
    }
}
