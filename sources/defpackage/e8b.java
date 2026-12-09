package defpackage;

import android.content.Context;
public final class e8b extends m8b {
    public final boolean n0;
    public final int o0;
    public final p8b p0;

    public e8b(p8b p8bVar, Context context, iwb iwbVar, boolean z, int i) {
        super(context, iwbVar);
        this.p0 = p8bVar;
        this.n0 = z;
        this.o0 = i;
    }

    @Override
    public final void e(int i) {
        long j = i;
        p8b p8bVar = this.p0;
        p8bVar.D0(j);
        l61 l61Var = p8bVar.s1;
        if (l61Var != null) {
            l61Var.i(y7b.Z0(false, kh6.a0(null, null, 2131744637, kh6.E(j, ',')), p8bVar.I1), true, true);
        }
        if (this.n0) {
            if6 if6Var = p8bVar.w1;
            if6Var.g = j;
            p8bVar.x1.set(if6Var);
            int i2 = this.o0;
            f(rl5.b(i2, i, 3), rl5.b(i2, i, 4), true);
        }
    }

    @Override
    public final void setValue(int i) {
        super.setValue(i);
        if (this.n0) {
            int i2 = this.o0;
            f(rl5.b(i2, i, 3), rl5.b(i2, i, 4), true);
        }
    }
}
