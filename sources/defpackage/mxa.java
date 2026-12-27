package defpackage;

import android.content.Context;
import android.view.View;
public final class mxa extends kce {
    public static final int b = 0;

    static {
        kce.h(new kce());
    }

    public static lce i(k17 k17Var, rhe rheVar) {
        lce M = lce.M(mxa.class);
        M.H = k17Var;
        M.I = rheVar;
        return M;
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        nxa nxaVar = (nxa) view;
        Object obj = lceVar.H;
        if (obj instanceof vh7) {
            nxaVar.f((vh7) obj, z);
        } else if (obj instanceof k17) {
            k17 k17Var = (k17) obj;
            nxaVar.setTag(k17Var);
            nxaVar.f(k17Var.e, z);
        }
        Object obj2 = lceVar.I;
        if (obj2 instanceof rhe) {
            nxaVar.setNeedPlayMessageListener((rhe) obj2);
        }
        nxaVar.e(lceVar.e, false);
    }

    @Override
    public final boolean c(lce lceVar, lce lceVar2) {
        if (lceVar.d == lceVar2.d && lceVar.H == lceVar2.H) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        nxa nxaVar = new nxa(0, krdVar, context);
        nxaVar.setCheckForButtonPress(true);
        return nxaVar;
    }

    @Override
    public final boolean e(lce lceVar, lce lceVar2) {
        if (lceVar.d == lceVar2.d && lceVar.H == lceVar2.H) {
            return true;
        }
        return false;
    }
}
