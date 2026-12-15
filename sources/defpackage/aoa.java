package defpackage;

import android.content.Context;
import android.view.View;
public final class aoa extends yhc {
    public static final int b = 0;

    static {
        yhc.h(new yhc());
    }

    public static zhc i(hu6 hu6Var, rmc rmcVar) {
        zhc M = zhc.M(aoa.class);
        M.H = hu6Var;
        M.I = rmcVar;
        return M;
    }

    @Override
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        boa boaVar = (boa) view;
        Object obj = zhcVar.H;
        if (obj instanceof xa7) {
            boaVar.f((xa7) obj, z);
        } else if (obj instanceof hu6) {
            hu6 hu6Var = (hu6) obj;
            boaVar.setTag(hu6Var);
            boaVar.f(hu6Var.e, z);
        }
        Object obj2 = zhcVar.I;
        if (obj2 instanceof rmc) {
            boaVar.setNeedPlayMessageListener((rmc) obj2);
        }
        boaVar.e(zhcVar.e, false);
    }

    @Override
    public final boolean c(zhc zhcVar, zhc zhcVar2) {
        if (zhcVar.d == zhcVar2.d && zhcVar.H == zhcVar2.H) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        boa boaVar = new boa(0, rxbVar, context);
        boaVar.setCheckForButtonPress(true);
        return boaVar;
    }

    @Override
    public final boolean e(zhc zhcVar, zhc zhcVar2) {
        if (zhcVar.d == zhcVar2.d && zhcVar.H == zhcVar2.H) {
            return true;
        }
        return false;
    }
}
