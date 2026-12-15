package defpackage;

import android.content.Context;
import android.view.View;
public final class doa extends fic {
    public static final int b = 0;

    static {
        fic.h(new fic());
    }

    public static gic i(ju6 ju6Var, ymc ymcVar) {
        gic M = gic.M(doa.class);
        M.H = ju6Var;
        M.I = ymcVar;
        return M;
    }

    @Override
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        eoa eoaVar = (eoa) view;
        Object obj = gicVar.H;
        if (obj instanceof ab7) {
            eoaVar.f((ab7) obj, z);
        } else if (obj instanceof ju6) {
            ju6 ju6Var = (ju6) obj;
            eoaVar.setTag(ju6Var);
            eoaVar.f(ju6Var.e, z);
        }
        Object obj2 = gicVar.I;
        if (obj2 instanceof ymc) {
            eoaVar.setNeedPlayMessageListener((ymc) obj2);
        }
        eoaVar.e(gicVar.e, false);
    }

    @Override
    public final boolean c(gic gicVar, gic gicVar2) {
        if (gicVar.d == gicVar2.d && gicVar.H == gicVar2.H) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        eoa eoaVar = new eoa(0, yxbVar, context);
        eoaVar.setCheckForButtonPress(true);
        return eoaVar;
    }

    @Override
    public final boolean e(gic gicVar, gic gicVar2) {
        if (gicVar.d == gicVar2.d && gicVar.H == gicVar2.H) {
            return true;
        }
        return false;
    }
}
