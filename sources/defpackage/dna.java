package defpackage;

import android.content.Context;
public final class dna extends roa {
    public final uoa H;

    public dna(uoa uoaVar, Context context) {
        super(uoaVar, context, 0, false);
        this.H = uoaVar;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        uoa uoaVar = this.H;
        ona P = uoaVar.P(8);
        if (P != null && P.n.getVisibility() == 0) {
            uoaVar.g0.f();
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
