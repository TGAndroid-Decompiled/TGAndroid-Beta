package defpackage;

import android.content.Context;
public final class l5b extends t5b {
    public final boolean n0;
    public final int o0;
    public final w5b p0;

    public l5b(w5b w5bVar, Context context, stb stbVar, boolean z, int i) {
        super(context, stbVar);
        this.p0 = w5bVar;
        this.n0 = z;
        this.o0 = i;
    }

    @Override
    public final void e(int i) {
        long j = i;
        w5b w5bVar = this.p0;
        w5bVar.D0(j);
        b61 b61Var = w5bVar.s1;
        if (b61Var != null) {
            b61Var.i(f5b.Z0(false, qf6.a0(null, null, 2131744687, qf6.E(j, ',')), w5bVar.I1), true, true);
        }
        if (this.n0) {
            od6 od6Var = w5bVar.w1;
            od6Var.g = j;
            w5bVar.x1.set(od6Var);
            int i2 = this.o0;
            f(zj5.b(i2, i, 3), zj5.b(i2, i, 4), true);
        }
    }

    @Override
    public final void setValue(int i) {
        super.setValue(i);
        if (this.n0) {
            int i2 = this.o0;
            f(zj5.b(i2, i, 3), zj5.b(i2, i, 4), true);
        }
    }
}
