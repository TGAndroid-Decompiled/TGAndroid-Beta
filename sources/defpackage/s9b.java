package defpackage;

import android.content.Context;
public final class s9b extends aab {
    public final boolean n0;
    public final int o0;
    public final dab p0;

    public s9b(dab dabVar, Context context, cyb cybVar, boolean z, int i) {
        super(context, cybVar);
        this.p0 = dabVar;
        this.n0 = z;
        this.o0 = i;
    }

    @Override
    public final void e(int i) {
        long j = i;
        dab dabVar = this.p0;
        dabVar.D0(j);
        o61 o61Var = dabVar.s1;
        if (o61Var != null) {
            o61Var.i(m9b.a1(false, ki6.a0(null, null, 2131744607, ki6.E(j, ',')), dabVar.I1), true, true);
        }
        if (this.n0) {
            ig6 ig6Var = dabVar.w1;
            ig6Var.g = j;
            dabVar.x1.set(ig6Var);
            int i2 = this.o0;
            f(qm5.b(i2, i, 3), qm5.b(i2, i, 4), true);
        }
    }

    @Override
    public final void setValue(int i) {
        super.setValue(i);
        if (this.n0) {
            int i2 = this.o0;
            f(qm5.b(i2, i, 3), qm5.b(i2, i, 4), true);
        }
    }
}
