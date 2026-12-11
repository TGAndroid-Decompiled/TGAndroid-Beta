package defpackage;

import android.content.Context;
public final class cra extends bra {
    public final dra H;

    public cra(dra draVar, Context context, int i) {
        super(draVar.e, context, i, false);
        this.H = draVar;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        dra draVar = this.H;
        era eraVar = draVar.e;
        int i = draVar.a;
        int[] iArr = era.y2;
        ypa R = eraVar.R(i);
        if (R != null && R.n.getVisibility() == 0) {
            draVar.d.f();
        }
        if (R != null) {
            toa toaVar = R.w;
            feb febVar = this.s;
            if (febVar != null && (febVar.k() || (eraVar.f0() && this.s.g() > 0))) {
                z = true;
            } else {
                z = false;
            }
            toaVar.e(z, true);
        }
    }
}
