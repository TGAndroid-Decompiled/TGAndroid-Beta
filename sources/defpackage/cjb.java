package defpackage;

import android.content.Context;
public final class cjb extends kjb {
    public final boolean q0;
    public final int r0;
    public final njb s0;

    public cjb(njb njbVar, Context context, krd krdVar, boolean z, int i) {
        super(context, krdVar);
        this.s0 = njbVar;
        this.q0 = z;
        this.r0 = i;
    }

    @Override
    public final void e(int i) {
        long j = i;
        njb njbVar = this.s0;
        njbVar.E0(j);
        z71 z71Var = njbVar.v1;
        if (z71Var != null) {
            z71Var.i(wib.h1(false, qo6.a0(null, null, 2131744500, qo6.E(j, ',')), njbVar.L1), true, true);
        }
        if (this.q0) {
            om6 om6Var = njbVar.z1;
            om6Var.g = j;
            njbVar.A1.set(om6Var);
            int i2 = this.r0;
            f(gs5.b(i2, i, 3), gs5.b(i2, i, 4), true);
        }
    }

    @Override
    public final void setValue(int i) {
        super.setValue(i);
        if (this.q0) {
            int i2 = this.r0;
            f(gs5.b(i2, i, 3), gs5.b(i2, i, 4), true);
        }
    }
}
