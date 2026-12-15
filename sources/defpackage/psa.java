package defpackage;

import android.content.Context;
public final class psa extends osa {
    public final qsa H;

    public psa(qsa qsaVar, Context context, int i) {
        super(qsaVar.e, context, i, false);
        this.H = qsaVar;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        qsa qsaVar = this.H;
        rsa rsaVar = qsaVar.e;
        int i = qsaVar.a;
        int[] iArr = rsa.y2;
        lra R = rsaVar.R(i);
        if (R != null && R.n.getVisibility() == 0) {
            qsaVar.d.f();
        }
        if (R != null) {
            gqa gqaVar = R.w;
            vfb vfbVar = this.s;
            if (vfbVar != null && (vfbVar.k() || (rsaVar.f0() && this.s.g() > 0))) {
                z = true;
            } else {
                z = false;
            }
            gqaVar.e(z, true);
        }
    }
}
