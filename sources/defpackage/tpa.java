package defpackage;

import android.content.Context;
public final class tpa extends hra {
    public final kra H;

    public tpa(kra kraVar, Context context) {
        super(kraVar, context, 0, false);
        this.H = kraVar;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        kra kraVar = this.H;
        eqa R = kraVar.R(8);
        if (R != null && R.n.getVisibility() == 0) {
            kraVar.g0.f();
        }
        if (R != null) {
            apa apaVar = R.w;
            keb kebVar = this.s;
            if (kebVar != null && (kebVar.k() || (kraVar.f0() && this.s.g() > 0))) {
                z = true;
            } else {
                z = false;
            }
            apaVar.e(z, true);
        }
    }
}
