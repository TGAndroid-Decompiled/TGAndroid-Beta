package defpackage;

import android.content.Context;
public final class soa extends roa {
    public final toa H;

    public soa(toa toaVar, Context context, int i) {
        super(toaVar.e, context, i, false);
        this.H = toaVar;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        toa toaVar = this.H;
        uoa uoaVar = toaVar.e;
        int i = toaVar.a;
        int[] iArr = uoa.t2;
        ona P = uoaVar.P(i);
        if (P != null && P.n.getVisibility() == 0) {
            toaVar.d.f();
        }
        if (P != null) {
            kma kmaVar = P.w;
            qbb qbbVar = this.s;
            if (qbbVar != null && (qbbVar.k() || (uoaVar.d0() && this.s.g() > 0))) {
                z = true;
            } else {
                z = false;
            }
            kmaVar.e(z, true);
        }
    }
}
