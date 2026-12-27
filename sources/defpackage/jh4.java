package defpackage;

import android.content.Context;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;
public final class jh4 extends kce {
    public static final int b = 0;

    static {
        kce.h(new kce());
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        mh4 mh4Var;
        qh4 qh4Var = (qh4) view;
        qh4Var.f0 = z;
        if (ceeVar instanceof mh4) {
            mh4Var = (mh4) ceeVar;
        } else {
            mh4Var = null;
        }
        qh4Var.setHost(mh4Var);
        if (qh4Var.N0 != 0.0f) {
            qh4Var.N0 = 0.0f;
            qh4Var.invalidate();
        }
        qh4Var.setScrimHidden(false);
        qh4Var.x((vh7) lceVar.H, (ArrayList) lceVar.I);
        qh4Var.invalidate();
    }

    @Override
    public final boolean c(lce lceVar, lce lceVar2) {
        if (lceVar.H == lceVar2.H && Objects.equals(lceVar.I, lceVar2.I) && lceVar.j == lceVar2.j) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new qh4(i, krdVar, context);
    }

    @Override
    public final boolean e(lce lceVar, lce lceVar2) {
        if (lceVar.d == lceVar2.d && lceVar.C == lceVar2.C) {
            return true;
        }
        return false;
    }
}
