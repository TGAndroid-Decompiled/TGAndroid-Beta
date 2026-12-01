package defpackage;

import android.content.Context;
public final class oma extends boa {
    public final eoa H;

    public oma(eoa eoaVar, Context context) {
        super(eoaVar, context, 0, false);
        this.H = eoaVar;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        eoa eoaVar = this.H;
        zma P = eoaVar.P(8);
        if (P != null && P.n.getVisibility() == 0) {
            eoaVar.g0.f();
        }
        if (P != null) {
            vla vlaVar = P.w;
            wab wabVar = this.s;
            if (wabVar != null && (wabVar.k() || (eoaVar.d0() && this.s.g() > 0))) {
                z = true;
            } else {
                z = false;
            }
            vlaVar.e(z, true);
        }
    }
}
