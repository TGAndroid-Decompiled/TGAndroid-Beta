package defpackage;

import android.content.Context;
public final class p15 extends t8a {
    public final byte t2 = 0;
    public final d25 u2;

    public p15(d25 d25Var, Context context, int i, y05 y05Var, long j, k15 k15Var) {
        super(context, i, null, y05Var, j, k15Var, false, false);
        this.u2 = d25Var;
    }

    @Override
    public final j41 V0() {
        byte b = this.t2;
        d25 d25Var = this.u2;
        switch (b) {
            case 0:
                return new j41(d25Var.c, d25Var.K0);
            default:
                return new j41(d25Var.c, d25Var.K0);
        }
    }

    public p15(d25 d25Var, Context context, int i, fwc fwcVar, long j, k15 k15Var, boolean z, boolean z2) {
        super(context, i, fwcVar, null, j, k15Var, z, z2);
        this.u2 = d25Var;
    }
}
