package defpackage;

import android.content.Context;
import android.view.View;
public final class pcb extends bdc {
    public static final int c = 0;
    public as2 b;

    static {
        bdc.h(new bdc());
    }

    @Override
    public final void a(qb9 qb9Var, View view, cdc cdcVar) {
        boolean z;
        foa foaVar = (foa) view;
        if (cdcVar != null && cdcVar.h) {
            z = true;
        } else {
            z = false;
        }
        foaVar.l(z, false);
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        foa foaVar = (foa) view;
        foaVar.k(cdcVar.w, (z77) cdcVar.H, false);
        foaVar.i(cdcVar.e, false);
        foaVar.l(cdcVar.h, false);
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        if (this.b == null) {
            this.b = new as2(context, vsbVar);
        }
        foa foaVar = new foa(context, this.b, i);
        foaVar.x0 = true;
        foaVar.e0 = true;
        return foaVar;
    }

    @Override
    public final boolean e(cdc cdcVar, cdc cdcVar2) {
        if (cdcVar.r == cdcVar2.r && cdcVar.e == cdcVar2.e && cdcVar.C == cdcVar2.C) {
            return true;
        }
        return false;
    }
}
