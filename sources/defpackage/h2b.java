package defpackage;

import android.content.Context;
public final class h2b extends p2b {
    public final boolean n0;
    public final int o0;
    public final s2b p0;

    public h2b(s2b s2bVar, Context context, kqb kqbVar, boolean z, int i) {
        super(context, kqbVar);
        this.p0 = s2bVar;
        this.n0 = z;
        this.o0 = i;
    }

    @Override
    public final void e(int i) {
        long j = i;
        s2b s2bVar = this.p0;
        s2bVar.J0(j);
        d51 d51Var = s2bVar.w1;
        if (d51Var != null) {
            d51Var.i(b2b.Y0(false, sc6.a0(null, null, 2131744696, sc6.E(j, ',')), s2bVar.M1), true, true);
        }
        if (this.n0) {
            qa6 qa6Var = s2bVar.A1;
            qa6Var.g = j;
            s2bVar.B1.set(qa6Var);
            int i2 = this.o0;
            f(ch5.b(i2, i, 3), ch5.b(i2, i, 4), true);
        }
    }

    @Override
    public final void setValue(int i) {
        super.setValue(i);
        if (this.n0) {
            int i2 = this.o0;
            f(ch5.b(i2, i, 3), ch5.b(i2, i, 4), true);
        }
    }
}
