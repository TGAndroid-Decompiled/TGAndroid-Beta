package defpackage;

import android.content.Context;
public final class k5b extends s5b {
    public final boolean n0;
    public final int o0;
    public final v5b p0;

    public k5b(v5b v5bVar, Context context, rtb rtbVar, boolean z, int i) {
        super(context, rtbVar);
        this.p0 = v5bVar;
        this.n0 = z;
        this.o0 = i;
    }

    @Override
    public final void e(int i) {
        long j = i;
        v5b v5bVar = this.p0;
        v5bVar.D0(j);
        a61 a61Var = v5bVar.s1;
        if (a61Var != null) {
            a61Var.i(e5b.Z0(false, of6.a0(null, null, 2131744690, of6.E(j, ',')), v5bVar.I1), true, true);
        }
        if (this.n0) {
            md6 md6Var = v5bVar.w1;
            md6Var.g = j;
            v5bVar.x1.set(md6Var);
            int i2 = this.o0;
            f(xj5.b(i2, i, 3), xj5.b(i2, i, 4), true);
        }
    }

    @Override
    public final void setValue(int i) {
        super.setValue(i);
        if (this.n0) {
            int i2 = this.o0;
            f(xj5.b(i2, i, 3), xj5.b(i2, i, 4), true);
        }
    }
}
