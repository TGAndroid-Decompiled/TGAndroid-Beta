package defpackage;

import android.content.Context;
public final class roa extends qoa {
    public final soa H;

    public roa(soa soaVar, Context context, int i) {
        super(soaVar.e, context, i, false);
        this.H = soaVar;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        soa soaVar = this.H;
        toa toaVar = soaVar.e;
        int i = soaVar.a;
        int[] iArr = toa.t2;
        nna P = toaVar.P(i);
        if (P != null && P.n.getVisibility() == 0) {
            soaVar.d.f();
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
