package defpackage;

import android.content.Context;
import android.view.View;
public final class ewa extends yqc {
    public static final int b = 0;

    static {
        yqc.h(new yqc());
    }

    public static zqc i(g07 g07Var, zvc zvcVar) {
        zqc M = zqc.M(ewa.class);
        M.H = g07Var;
        M.I = zvcVar;
        return M;
    }

    @Override
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        fwa fwaVar = (fwa) view;
        Object obj = zqcVar.H;
        if (obj instanceof ug7) {
            fwaVar.f((ug7) obj, z);
        } else if (obj instanceof g07) {
            g07 g07Var = (g07) obj;
            fwaVar.setTag(g07Var);
            fwaVar.f(g07Var.e, z);
        }
        Object obj2 = zqcVar.I;
        if (obj2 instanceof zvc) {
            fwaVar.setNeedPlayMessageListener((zvc) obj2);
        }
        fwaVar.e(zqcVar.e, false);
    }

    @Override
    public final boolean c(zqc zqcVar, zqc zqcVar2) {
        if (zqcVar.d == zqcVar2.d && zqcVar.H == zqcVar2.H) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        fwa fwaVar = new fwa(0, f6cVar, context);
        fwaVar.setCheckForButtonPress(true);
        return fwaVar;
    }

    @Override
    public final boolean e(zqc zqcVar, zqc zqcVar2) {
        if (zqcVar.d == zqcVar2.d && zqcVar.H == zqcVar2.H) {
            return true;
        }
        return false;
    }
}
