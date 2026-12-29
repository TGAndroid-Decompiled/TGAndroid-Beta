package defpackage;

import android.content.Context;
public final class r9b extends z9b {
    public final boolean q0;
    public final int r0;
    public final cab s0;

    public r9b(cab cabVar, Context context, ule uleVar, boolean z, int i) {
        super(context, uleVar);
        this.s0 = cabVar;
        this.q0 = z;
        this.r0 = i;
    }

    @Override
    public final void e(int i) {
        long j = i;
        cab cabVar = this.s0;
        cabVar.E0(j);
        w61 w61Var = cabVar.v1;
        if (w61Var != null) {
            w61Var.i(l9b.h1(false, fj6.a0(null, null, 2131744467, fj6.E(j, ',')), cabVar.L1), true, true);
        }
        if (this.q0) {
            mg6 mg6Var = cabVar.z1;
            mg6Var.g = j;
            cabVar.A1.set(mg6Var);
            int i2 = this.r0;
            f(tm5.b(i2, i, 3), tm5.b(i2, i, 4), true);
        }
    }

    @Override
    public final void setValue(int i) {
        super.setValue(i);
        if (this.q0) {
            int i2 = this.r0;
            f(tm5.b(i2, i, 3), tm5.b(i2, i, 4), true);
        }
    }
}
