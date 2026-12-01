package defpackage;

import android.content.Context;
public final class coa extends boa {
    public final doa H;

    public coa(doa doaVar, Context context, int i) {
        super(doaVar.e, context, i, false);
        this.H = doaVar;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        doa doaVar = this.H;
        eoa eoaVar = doaVar.e;
        int i = doaVar.a;
        int[] iArr = eoa.t2;
        zma P = eoaVar.P(i);
        if (P != null && P.n.getVisibility() == 0) {
            doaVar.d.f();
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
