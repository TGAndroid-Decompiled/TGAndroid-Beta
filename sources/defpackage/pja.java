package defpackage;

import android.content.Context;
import android.view.View;
public final class pja extends bdc {
    public static final int b = 0;

    static {
        bdc.h(new bdc());
    }

    public static cdc i(ir6 ir6Var, qhc qhcVar) {
        cdc K = cdc.K(pja.class);
        K.H = ir6Var;
        K.I = qhcVar;
        return K;
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        qja qjaVar = (qja) view;
        Object obj = cdcVar.H;
        if (obj instanceof z77) {
            qjaVar.f((z77) obj, z);
        } else if (obj instanceof ir6) {
            ir6 ir6Var = (ir6) obj;
            qjaVar.setTag(ir6Var);
            qjaVar.f(ir6Var.e, z);
        }
        Object obj2 = cdcVar.I;
        if (obj2 instanceof qhc) {
            qjaVar.setNeedPlayMessageListener((qhc) obj2);
        }
        qjaVar.e(cdcVar.e, false);
    }

    @Override
    public final boolean c(cdc cdcVar, cdc cdcVar2) {
        if (cdcVar.d == cdcVar2.d && cdcVar.H == cdcVar2.H) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        qja qjaVar = new qja(0, vsbVar, context);
        qjaVar.setCheckForButtonPress(true);
        return qjaVar;
    }

    @Override
    public final boolean e(cdc cdcVar, cdc cdcVar2) {
        if (cdcVar.d == cdcVar2.d && cdcVar.H == cdcVar2.H) {
            return true;
        }
        return false;
    }
}
