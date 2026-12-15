package defpackage;

import android.content.Context;
import android.view.View;
public final class thb extends fic {
    public static final int c = 0;
    public it2 b;

    static {
        fic.h(new fic());
    }

    @Override
    public final void a(dg9 dg9Var, View view, gic gicVar) {
        boolean z;
        tsa tsaVar = (tsa) view;
        if (gicVar != null && gicVar.h) {
            z = true;
        } else {
            z = false;
        }
        tsaVar.l(z, false);
    }

    @Override
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        tsa tsaVar = (tsa) view;
        tsaVar.k(gicVar.w, (ab7) gicVar.H, false);
        tsaVar.i(gicVar.e, false);
        tsaVar.l(gicVar.h, false);
    }

    @Override
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        if (this.b == null) {
            this.b = new it2(context, yxbVar);
        }
        tsa tsaVar = new tsa(context, this.b, i);
        tsaVar.x0 = true;
        tsaVar.e0 = true;
        return tsaVar;
    }

    @Override
    public final boolean e(gic gicVar, gic gicVar2) {
        if (gicVar.r == gicVar2.r && gicVar.e == gicVar2.e && gicVar.C == gicVar2.C) {
            return true;
        }
        return false;
    }
}
