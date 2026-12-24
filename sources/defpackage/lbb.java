package defpackage;

import android.content.Context;
public final class lbb extends tbb {
    public final boolean n0;
    public final int o0;
    public final wbb p0;

    public lbb(wbb wbbVar, Context context, k0c k0cVar, boolean z, int i) {
        super(context, k0cVar);
        this.p0 = wbbVar;
        this.n0 = z;
        this.o0 = i;
    }

    @Override
    public final void e(int i) {
        long j = i;
        wbb wbbVar = this.p0;
        wbbVar.E0(j);
        l61 l61Var = wbbVar.s1;
        if (l61Var != null) {
            l61Var.i(fbb.a1(false, wi6.a0(null, null, 2131744528, wi6.E(j, ',')), wbbVar.I1), true, true);
        }
        if (this.n0) {
            ug6 ug6Var = wbbVar.w1;
            ug6Var.g = j;
            wbbVar.x1.set(ug6Var);
            int i2 = this.o0;
            f(bn5.b(i2, i, 3), bn5.b(i2, i, 4), true);
        }
    }

    @Override
    public final void setValue(int i) {
        super.setValue(i);
        if (this.n0) {
            int i2 = this.o0;
            f(bn5.b(i2, i, 3), bn5.b(i2, i, 4), true);
        }
    }
}
