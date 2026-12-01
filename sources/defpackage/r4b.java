package defpackage;

import android.content.Context;
public final class r4b extends z4b {
    public final boolean n0;
    public final int o0;
    public final c5b p0;

    public r4b(c5b c5bVar, Context context, ysb ysbVar, boolean z, int i) {
        super(context, ysbVar);
        this.p0 = c5bVar;
        this.n0 = z;
        this.o0 = i;
    }

    @Override
    public final void e(int i) {
        long j = i;
        c5b c5bVar = this.p0;
        c5bVar.D0(j);
        o51 o51Var = c5bVar.s1;
        if (o51Var != null) {
            o51Var.i(l4b.Y0(false, ve6.a0(null, null, 2131744696, ve6.E(j, ',')), c5bVar.I1), true, true);
        }
        if (this.n0) {
            tc6 tc6Var = c5bVar.w1;
            tc6Var.g = j;
            c5bVar.x1.set(tc6Var);
            int i2 = this.o0;
            f(ej5.b(i2, i, 3), ej5.b(i2, i, 4), true);
        }
    }

    @Override
    public final void setValue(int i) {
        super.setValue(i);
        if (this.n0) {
            int i2 = this.o0;
            f(ej5.b(i2, i, 3), ej5.b(i2, i, 4), true);
        }
    }
}
