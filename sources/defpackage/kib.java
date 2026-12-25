package defpackage;

import android.content.Context;
public final class kib extends sib {
    public final boolean q0;
    public final int r0;
    public final vib s0;

    public kib(vib vibVar, Context context, z6c z6cVar, boolean z, int i) {
        super(context, z6cVar);
        this.s0 = vibVar;
        this.q0 = z;
        this.r0 = i;
    }

    @Override
    public final void e(int i) {
        long j = i;
        vib vibVar = this.s0;
        vibVar.E0(j);
        d81 d81Var = vibVar.v1;
        if (d81Var != null) {
            d81Var.i(eib.h1(false, uo6.a0(null, null, 2131744500, uo6.E(j, ',')), vibVar.L1), true, true);
        }
        if (this.q0) {
            sm6 sm6Var = vibVar.z1;
            sm6Var.g = j;
            vibVar.A1.set(sm6Var);
            int i2 = this.r0;
            f(ls5.b(i2, i, 3), ls5.b(i2, i, 4), true);
        }
    }

    @Override
    public final void setValue(int i) {
        super.setValue(i);
        if (this.q0) {
            int i2 = this.r0;
            f(ls5.b(i2, i, 3), ls5.b(i2, i, 4), true);
        }
    }
}
