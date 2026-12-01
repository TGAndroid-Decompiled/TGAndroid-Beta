package defpackage;

import android.content.Context;
public final class oma extends coa {
    public final foa H;

    public oma(foa foaVar, Context context) {
        super(foaVar, context, 0, false);
        this.H = foaVar;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        foa foaVar = this.H;
        zma P = foaVar.P(8);
        if (P != null && P.n.getVisibility() == 0) {
            foaVar.g0.f();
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
