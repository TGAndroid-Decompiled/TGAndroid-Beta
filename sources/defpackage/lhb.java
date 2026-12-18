package defpackage;

import android.content.Context;
public final class lhb extends thb {
    public final boolean q0;
    public final int r0;
    public final whb s0;

    public lhb(whb whbVar, Context context, f6c f6cVar, boolean z, int i) {
        super(context, f6cVar);
        this.s0 = whbVar;
        this.q0 = z;
        this.r0 = i;
    }

    @Override
    public final void e(int i) {
        long j = i;
        whb whbVar = this.s0;
        whbVar.D0(j);
        f71 f71Var = whbVar.v1;
        if (f71Var != null) {
            f71Var.i(fhb.h1(false, on6.a0(null, null, 2131744571, on6.E(j, ',')), whbVar.L1), true, true);
        }
        if (this.q0) {
            ml6 ml6Var = whbVar.z1;
            ml6Var.g = j;
            whbVar.A1.set(ml6Var);
            int i2 = this.r0;
            f(ir5.b(i2, i, 3), ir5.b(i2, i, 4), true);
        }
    }

    @Override
    public final void setValue(int i) {
        super.setValue(i);
        if (this.q0) {
            int i2 = this.r0;
            f(ir5.b(i2, i, 3), ir5.b(i2, i, 4), true);
        }
    }
}
