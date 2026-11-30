package defpackage;

import android.content.Context;
import android.view.View;
public final class hha extends sac {
    public static final int b = 0;

    static {
        sac.h(new sac());
    }

    public static tac i(ip6 ip6Var, hfc hfcVar) {
        tac K = tac.K(hha.class);
        K.H = ip6Var;
        K.I = hfcVar;
        return K;
    }

    @Override
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        iha ihaVar = (iha) view;
        Object obj = tacVar.H;
        if (obj instanceof y57) {
            ihaVar.f((y57) obj, z);
        } else if (obj instanceof ip6) {
            ip6 ip6Var = (ip6) obj;
            ihaVar.setTag(ip6Var);
            ihaVar.f(ip6Var.e, z);
        }
        Object obj2 = tacVar.I;
        if (obj2 instanceof hfc) {
            ihaVar.setNeedPlayMessageListener((hfc) obj2);
        }
        ihaVar.e(tacVar.e, false);
    }

    @Override
    public final boolean c(tac tacVar, tac tacVar2) {
        if (tacVar.d == tacVar2.d && tacVar.H == tacVar2.H) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        iha ihaVar = new iha(0, kqbVar, context);
        ihaVar.setCheckForButtonPress(true);
        return ihaVar;
    }

    @Override
    public final boolean e(tac tacVar, tac tacVar2) {
        if (tacVar.d == tacVar2.d && tacVar.H == tacVar2.H) {
            return true;
        }
        return false;
    }
}
