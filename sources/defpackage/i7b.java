package defpackage;

import android.content.Context;
public final class i7b extends q7b {
    public final boolean n0;
    public final int o0;
    public final t7b p0;

    public i7b(t7b t7bVar, Context context, nvb nvbVar, boolean z, int i) {
        super(context, nvbVar);
        this.p0 = t7bVar;
        this.n0 = z;
        this.o0 = i;
    }

    @Override
    public final void e(int i) {
        long j = i;
        t7b t7bVar = this.p0;
        t7bVar.D0(j);
        g61 g61Var = t7bVar.s1;
        if (g61Var != null) {
            g61Var.i(c7b.Z0(false, fg6.a0(null, null, 2131744646, fg6.E(j, ',')), t7bVar.I1), true, true);
        }
        if (this.n0) {
            de6 de6Var = t7bVar.w1;
            de6Var.g = j;
            t7bVar.x1.set(de6Var);
            int i2 = this.o0;
            f(nk5.b(i2, i, 3), nk5.b(i2, i, 4), true);
        }
    }

    @Override
    public final void setValue(int i) {
        super.setValue(i);
        if (this.n0) {
            int i2 = this.o0;
            f(nk5.b(i2, i, 3), nk5.b(i2, i, 4), true);
        }
    }
}
