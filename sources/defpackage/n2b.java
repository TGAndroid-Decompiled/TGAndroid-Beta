package defpackage;

import android.content.Context;
public final class n2b extends v2b {
    public final boolean n0;
    public final int o0;
    public final y2b p0;

    public n2b(y2b y2bVar, Context context, wqb wqbVar, boolean z, int i) {
        super(context, wqbVar);
        this.p0 = y2bVar;
        this.n0 = z;
        this.o0 = i;
    }

    @Override
    public final void e(int i) {
        long j = i;
        y2b y2bVar = this.p0;
        y2bVar.J0(j);
        c61 c61Var = y2bVar.w1;
        if (c61Var != null) {
            c61Var.i(h2b.Z0(false, nd6.a0(null, null, 2131744672, nd6.E(j, ',')), y2bVar.M1), true, true);
        }
        if (this.n0) {
            mb6 mb6Var = y2bVar.A1;
            mb6Var.g = j;
            y2bVar.B1.set(mb6Var);
            int i2 = this.o0;
            f(xh5.b(i2, i, 3), xh5.b(i2, i, 4), true);
        }
    }

    @Override
    public final void setValue(int i) {
        super.setValue(i);
        if (this.n0) {
            int i2 = this.o0;
            f(xh5.b(i2, i, 3), xh5.b(i2, i, 4), true);
        }
    }
}
