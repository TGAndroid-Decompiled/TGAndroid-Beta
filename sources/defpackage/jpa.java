package defpackage;

import android.content.Context;
public final class jpa extends nsa {
    public final qsa H;

    public jpa(qsa qsaVar, Context context) {
        super(qsaVar, context, 0, true);
        this.H = qsaVar;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        qsa qsaVar = this.H;
        kra R = qsaVar.R(9);
        if (R != null && R.n.getVisibility() == 0) {
            qsaVar.i0.f();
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
