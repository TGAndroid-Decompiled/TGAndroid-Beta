package defpackage;

import android.content.Context;
public final class nia extends pla {
    public final sla H;

    public nia(sla slaVar, Context context) {
        super(slaVar, context, 0, true);
        this.H = slaVar;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        sla slaVar = this.H;
        nka P = slaVar.P(9);
        if (P != null && P.n.getVisibility() == 0) {
            slaVar.i0.f();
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
