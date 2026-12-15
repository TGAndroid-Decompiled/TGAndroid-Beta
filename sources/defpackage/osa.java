package defpackage;

import android.content.Context;
public final class osa extends nsa {
    public final psa H;

    public osa(psa psaVar, Context context, int i) {
        super(psaVar.e, context, i, false);
        this.H = psaVar;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        psa psaVar = this.H;
        qsa qsaVar = psaVar.e;
        int i = psaVar.a;
        int[] iArr = qsa.y2;
        kra R = qsaVar.R(i);
        if (R != null && R.n.getVisibility() == 0) {
            psaVar.d.f();
        }
        if (R != null) {
            fqa fqaVar = R.w;
            ufb ufbVar = this.s;
            if (ufbVar != null && (ufbVar.k() || (qsaVar.f0() && this.s.g() > 0))) {
                z = true;
            } else {
                z = false;
            }
            fqaVar.e(z, true);
        }
    }
}
