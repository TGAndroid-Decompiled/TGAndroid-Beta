package defpackage;

import android.content.Context;
public final class o4b extends w4b {
    public final boolean n0;
    public final int o0;
    public final z4b p0;

    public o4b(z4b z4bVar, Context context, vsb vsbVar, boolean z, int i) {
        super(context, vsbVar);
        this.p0 = z4bVar;
        this.n0 = z;
        this.o0 = i;
    }

    @Override
    public final void e(int i) {
        long j = i;
        z4b z4bVar = this.p0;
        z4bVar.D0(j);
        o51 o51Var = z4bVar.s1;
        if (o51Var != null) {
            o51Var.i(i4b.Y0(false, ue6.a0(null, null, 2131744696, ue6.E(j, ',')), z4bVar.I1), true, true);
        }
        if (this.n0) {
            sc6 sc6Var = z4bVar.w1;
            sc6Var.g = j;
            z4bVar.x1.set(sc6Var);
            int i2 = this.o0;
            f(dj5.b(i2, i, 3), dj5.b(i2, i, 4), true);
        }
    }

    @Override
    public final void setValue(int i) {
        super.setValue(i);
        if (this.n0) {
            int i2 = this.o0;
            f(dj5.b(i2, i, 3), dj5.b(i2, i, 4), true);
        }
    }
}
