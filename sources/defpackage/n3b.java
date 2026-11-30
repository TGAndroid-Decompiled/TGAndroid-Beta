package defpackage;

import android.content.Context;
public final class n3b extends v3b {
    public final boolean n0;
    public final int o0;
    public final y3b p0;

    public n3b(y3b y3bVar, Context context, trb trbVar, boolean z, int i) {
        super(context, trbVar);
        this.p0 = y3bVar;
        this.n0 = z;
        this.o0 = i;
    }

    @Override
    public final void e(int i) {
        long j = i;
        y3b y3bVar = this.p0;
        y3bVar.J0(j);
        d51 d51Var = y3bVar.w1;
        if (d51Var != null) {
            d51Var.i(h3b.Y0(false, xd6.a0(null, null, 2131744696, xd6.E(j, ',')), y3bVar.M1), true, true);
        }
        if (this.n0) {
            vb6 vb6Var = y3bVar.A1;
            vb6Var.g = j;
            y3bVar.B1.set(vb6Var);
            int i2 = this.o0;
            f(gi5.b(i2, i, 3), gi5.b(i2, i, 4), true);
        }
    }

    @Override
    public final void setValue(int i) {
        super.setValue(i);
        if (this.n0) {
            int i2 = this.o0;
            f(gi5.b(i2, i, 3), gi5.b(i2, i, 4), true);
        }
    }
}
