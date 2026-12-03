package defpackage;

import android.content.Context;
public final class cna extends qoa {
    public final toa H;

    public cna(toa toaVar, Context context) {
        super(toaVar, context, 0, false);
        this.H = toaVar;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        toa toaVar = this.H;
        nna P = toaVar.P(8);
        if (P != null && P.n.getVisibility() == 0) {
            toaVar.g0.f();
        }
        if (P != null) {
            jma jmaVar = P.w;
            pbb pbbVar = this.s;
            if (pbbVar != null && (pbbVar.k() || (toaVar.d0() && this.s.g() > 0))) {
                z = true;
            } else {
                z = false;
            }
            jmaVar.e(z, true);
        }
    }
}
