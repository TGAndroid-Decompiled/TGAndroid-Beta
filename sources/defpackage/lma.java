package defpackage;

import android.content.Context;
public final class lma extends zna {
    public final coa H;

    public lma(coa coaVar, Context context) {
        super(coaVar, context, 0, false);
        this.H = coaVar;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        coa coaVar = this.H;
        wma P = coaVar.P(8);
        if (P != null && P.n.getVisibility() == 0) {
            coaVar.g0.f();
        }
        if (P != null) {
            sla slaVar = P.w;
            tab tabVar = this.s;
            if (tabVar != null && (tabVar.k() || (coaVar.d0() && this.s.g() > 0))) {
                z = true;
            } else {
                z = false;
            }
            slaVar.e(z, true);
        }
    }
}
