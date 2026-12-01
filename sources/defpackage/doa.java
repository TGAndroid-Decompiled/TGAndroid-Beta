package defpackage;

import android.content.Context;
public final class doa extends coa {
    public final eoa H;

    public doa(eoa eoaVar, Context context, int i) {
        super(eoaVar.e, context, i, false);
        this.H = eoaVar;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        eoa eoaVar = this.H;
        foa foaVar = eoaVar.e;
        int i = eoaVar.a;
        int[] iArr = foa.t2;
        zma P = foaVar.P(i);
        if (P != null && P.n.getVisibility() == 0) {
            eoaVar.d.f();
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
