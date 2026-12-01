package defpackage;

import android.content.Context;
public final class ala extends coa {
    public final foa H;

    public ala(foa foaVar, Context context) {
        super(foaVar, context, 0, true);
        this.H = foaVar;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        foa foaVar = this.H;
        zma P = foaVar.P(9);
        if (P != null && P.n.getVisibility() == 0) {
            foaVar.i0.f();
        }
        if (P != null) {
            vla vlaVar = P.w;
            xab xabVar = this.s;
            if (xabVar != null && (xabVar.k() || (foaVar.d0() && this.s.g() > 0))) {
                z = true;
            } else {
                z = false;
            }
            vlaVar.e(z, true);
        }
    }
}
