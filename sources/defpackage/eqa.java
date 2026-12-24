package defpackage;

import android.content.Context;
import android.view.View;
public final class eqa extends xkc {
    public static final int b = 0;

    static {
        xkc.h(new xkc());
    }

    public static ykc i(nv6 nv6Var, dqc dqcVar) {
        ykc M = ykc.M(eqa.class);
        M.H = nv6Var;
        M.I = dqcVar;
        return M;
    }

    @Override
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        fqa fqaVar = (fqa) view;
        Object obj = ykcVar.H;
        if (obj instanceof fc7) {
            fqaVar.f((fc7) obj, z);
        } else if (obj instanceof nv6) {
            nv6 nv6Var = (nv6) obj;
            fqaVar.setTag(nv6Var);
            fqaVar.f(nv6Var.e, z);
        }
        Object obj2 = ykcVar.I;
        if (obj2 instanceof dqc) {
            fqaVar.setNeedPlayMessageListener((dqc) obj2);
        }
        fqaVar.e(ykcVar.e, false);
    }

    @Override
    public final boolean c(ykc ykcVar, ykc ykcVar2) {
        if (ykcVar.d == ykcVar2.d && ykcVar.H == ykcVar2.H) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        fqa fqaVar = new fqa(0, k0cVar, context);
        fqaVar.setCheckForButtonPress(true);
        return fqaVar;
    }

    @Override
    public final boolean e(ykc ykcVar, ykc ykcVar2) {
        if (ykcVar.d == ykcVar2.d && ykcVar.H == ykcVar2.H) {
            return true;
        }
        return false;
    }
}
