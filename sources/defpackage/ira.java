package defpackage;

import android.content.Context;
public final class ira extends hra {
    public final jra H;

    public ira(jra jraVar, Context context, int i) {
        super(jraVar.e, context, i, false);
        this.H = jraVar;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        jra jraVar = this.H;
        kra kraVar = jraVar.e;
        int i = jraVar.a;
        int[] iArr = kra.y2;
        eqa R = kraVar.R(i);
        if (R != null && R.n.getVisibility() == 0) {
            jraVar.d.f();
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
