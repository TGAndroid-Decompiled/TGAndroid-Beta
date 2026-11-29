package defpackage;

import android.content.Context;
import android.view.View;
public final class fz4 extends sxa {
    public final byte y3 = 0;
    public final nz0 z3;

    public fz4(rz4 rz4Var, Context context, int i, long j, wqb wqbVar) {
        super(context, i, j, wqbVar, null);
        this.z3 = rz4Var;
    }

    @Override
    public final int O() {
        switch (this.y3) {
            case 1:
                return ((sxa) this.z3).O();
            default:
                return super.O();
        }
    }

    @Override
    public final d41 j() {
        switch (this.y3) {
            case 0:
                rz4 rz4Var = (rz4) this.z3;
                return new d41(rz4Var.c, rz4Var.J0);
            default:
                return super.j();
        }
    }

    public fz4(sxa sxaVar, Context context, int i, long j, wqb wqbVar, View view) {
        super(context, i, j, wqbVar, view);
        this.z3 = sxaVar;
    }
}
