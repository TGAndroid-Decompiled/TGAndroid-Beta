package defpackage;

import android.content.Context;
import android.view.View;
public final class krb extends kce {
    public static final int c = 0;
    public iv2 b;

    static {
        kce.h(new kce());
    }

    @Override
    public final void a(oo9 oo9Var, View view, lce lceVar) {
        boolean z;
        v1b v1bVar = (v1b) view;
        if (lceVar != null && lceVar.h) {
            z = true;
        } else {
            z = false;
        }
        v1bVar.l(z, false);
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        v1b v1bVar = (v1b) view;
        v1bVar.k(lceVar.w, (vh7) lceVar.H, false);
        v1bVar.j(lceVar.e, false);
        v1bVar.l(lceVar.h, false);
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        if (this.b == null) {
            this.b = new iv2(context, krdVar);
        }
        v1b v1bVar = new v1b(context, this.b, i);
        v1bVar.A0 = true;
        v1bVar.h0 = true;
        return v1bVar;
    }

    @Override
    public final boolean e(lce lceVar, lce lceVar2) {
        if (lceVar.r == lceVar2.r && lceVar.e == lceVar2.e && lceVar.C == lceVar2.C) {
            return true;
        }
        return false;
    }
}
