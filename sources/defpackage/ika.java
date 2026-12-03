package defpackage;

import android.content.Context;
import android.view.View;
public final class ika extends aec {
    public static final int b = 0;

    static {
        aec.h(new aec());
    }

    public static bec i(bs6 bs6Var, qic qicVar) {
        bec L = bec.L(ika.class);
        L.H = bs6Var;
        L.I = qicVar;
        return L;
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        jka jkaVar = (jka) view;
        Object obj = becVar.H;
        if (obj instanceof s87) {
            jkaVar.f((s87) obj, z);
        } else if (obj instanceof bs6) {
            bs6 bs6Var = (bs6) obj;
            jkaVar.setTag(bs6Var);
            jkaVar.f(bs6Var.e, z);
        }
        Object obj2 = becVar.I;
        if (obj2 instanceof qic) {
            jkaVar.setNeedPlayMessageListener((qic) obj2);
        }
        jkaVar.e(becVar.e, false);
    }

    @Override
    public final boolean c(bec becVar, bec becVar2) {
        if (becVar.d == becVar2.d && becVar.H == becVar2.H) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        jka jkaVar = new jka(0, rtbVar, context);
        jkaVar.setCheckForButtonPress(true);
        return jkaVar;
    }

    @Override
    public final boolean e(bec becVar, bec becVar2) {
        if (becVar.d == becVar2.d && becVar.H == becVar2.H) {
            return true;
        }
        return false;
    }
}
