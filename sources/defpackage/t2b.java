package defpackage;

import android.content.Context;
public final class t2b extends b3b {
    public final boolean q0;
    public final int r0;
    public final e3b s0;

    public t2b(e3b e3bVar, Context context, wue wueVar, boolean z, int i) {
        super(context, wueVar);
        this.s0 = e3bVar;
        this.q0 = z;
        this.r0 = i;
    }

    @Override
    public final void e(int i) {
        long j = i;
        e3b e3bVar = this.s0;
        e3bVar.D0(j);
        k61 k61Var = e3bVar.v1;
        if (k61Var != null) {
            k61Var.i(n2b.h1(false, rf6.a0(null, null, 2131744465, rf6.E(j, ',')), e3bVar.L1), true, true);
        }
        if (this.q0) {
            yc6 yc6Var = e3bVar.z1;
            yc6Var.g = j;
            e3bVar.A1.set(yc6Var);
            int i2 = this.r0;
            f(pj5.b(i2, i, 3), pj5.b(i2, i, 4), true);
        }
    }

    @Override
    public final void setValue(int i) {
        super.setValue(i);
        if (this.q0) {
            int i2 = this.r0;
            f(pj5.b(i2, i, 3), pj5.b(i2, i, 4), true);
        }
    }
}
