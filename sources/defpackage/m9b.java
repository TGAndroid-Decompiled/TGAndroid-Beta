package defpackage;

import android.content.Context;
public final class m9b extends u9b {
    public final boolean n0;
    public final int o0;
    public final x9b p0;

    public m9b(x9b x9bVar, Context context, rxb rxbVar, boolean z, int i) {
        super(context, rxbVar);
        this.p0 = x9bVar;
        this.n0 = z;
        this.o0 = i;
    }

    @Override
    public final void e(int i) {
        long j = i;
        x9b x9bVar = this.p0;
        x9bVar.D0(j);
        o61 o61Var = x9bVar.s1;
        if (o61Var != null) {
            o61Var.i(g9b.a1(false, fi6.a0(null, null, 2131744607, fi6.E(j, ',')), x9bVar.I1), true, true);
        }
        if (this.n0) {
            dg6 dg6Var = x9bVar.w1;
            dg6Var.g = j;
            x9bVar.x1.set(dg6Var);
            int i2 = this.o0;
            f(lm5.b(i2, i, 3), lm5.b(i2, i, 4), true);
        }
    }

    @Override
    public final void setValue(int i) {
        super.setValue(i);
        if (this.n0) {
            int i2 = this.o0;
            f(lm5.b(i2, i, 3), lm5.b(i2, i, 4), true);
        }
    }
}
