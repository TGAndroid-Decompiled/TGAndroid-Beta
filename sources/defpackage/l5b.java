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
        a61 a61Var = w5bVar.s1;
        if (a61Var != null) {
            a61Var.i(f5b.Z0(false, pf6.a0(null, null, 2131744690, pf6.E(j, ',')), w5bVar.I1), true, true);
        }
        if (this.n0) {
            nd6 nd6Var = w5bVar.w1;
            nd6Var.g = j;
            w5bVar.x1.set(nd6Var);
            int i2 = this.o0;
            f(yj5.b(i2, i, 3), yj5.b(i2, i, 4), true);
        }
    }

    @Override
    public final void setValue(int i) {
        super.setValue(i);
        if (this.n0) {
            int i2 = this.o0;
            f(yj5.b(i2, i, 3), yj5.b(i2, i, 4), true);
        }
    }
}
