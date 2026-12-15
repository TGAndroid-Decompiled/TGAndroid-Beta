package defpackage;

import android.content.Context;
public final class q9b extends y9b {
    public final boolean n0;
    public final int o0;
    public final bab p0;

    public q9b(bab babVar, Context context, ayb aybVar, boolean z, int i) {
        super(context, aybVar);
        this.p0 = babVar;
        this.n0 = z;
        this.o0 = i;
    }

    @Override
    public final void e(int i) {
        long j = i;
        bab babVar = this.p0;
        babVar.D0(j);
        o61 o61Var = babVar.s1;
        if (o61Var != null) {
            o61Var.i(k9b.a1(false, ii6.a0(null, null, 2131744607, ii6.E(j, ',')), babVar.I1), true, true);
        }
        if (this.n0) {
            gg6 gg6Var = babVar.w1;
            gg6Var.g = j;
            babVar.x1.set(gg6Var);
            int i2 = this.o0;
            f(om5.b(i2, i, 3), om5.b(i2, i, 4), true);
        }
    }

    @Override
    public final void setValue(int i) {
        super.setValue(i);
        if (this.n0) {
            int i2 = this.o0;
            f(om5.b(i2, i, 3), om5.b(i2, i, 4), true);
        }
    }
}
