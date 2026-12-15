package defpackage;

import android.content.Context;
public final class p9b extends x9b {
    public final boolean n0;
    public final int o0;
    public final aab p0;

    public p9b(aab aabVar, Context context, yxb yxbVar, boolean z, int i) {
        super(context, yxbVar);
        this.p0 = aabVar;
        this.n0 = z;
        this.o0 = i;
    }

    @Override
    public final void e(int i) {
        long j = i;
        aab aabVar = this.p0;
        aabVar.D0(j);
        o61 o61Var = aabVar.s1;
        if (o61Var != null) {
            o61Var.i(j9b.a1(false, hi6.a0(null, null, 2131744607, hi6.E(j, ',')), aabVar.I1), true, true);
        }
        if (this.n0) {
            fg6 fg6Var = aabVar.w1;
            fg6Var.g = j;
            aabVar.x1.set(fg6Var);
            int i2 = this.o0;
            f(nm5.b(i2, i, 3), nm5.b(i2, i, 4), true);
        }
    }

    @Override
    public final void setValue(int i) {
        super.setValue(i);
        if (this.n0) {
            int i2 = this.o0;
            f(nm5.b(i2, i, 3), nm5.b(i2, i, 4), true);
        }
    }
}
