package defpackage;

import android.content.Context;
public final class qla extends pla {
    public final rla H;

    public qla(rla rlaVar, Context context, int i) {
        super(rlaVar.e, context, i, false);
        this.H = rlaVar;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        rla rlaVar = this.H;
        sla slaVar = rlaVar.e;
        int i = rlaVar.a;
        int[] iArr = sla.t2;
        nka P = slaVar.P(i);
        if (P != null && P.n.getVisibility() == 0) {
            rlaVar.d.f();
        }
        if (P != null) {
            jja jjaVar = P.w;
            l8b l8bVar = this.s;
            if (l8bVar != null && (l8bVar.k() || (slaVar.d0() && this.s.g() > 0))) {
                z = true;
            } else {
                z = false;
            }
            jjaVar.e(z, true);
        }
    }
}
