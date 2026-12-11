package defpackage;

import android.content.Context;
import android.view.View;
public final class o25 extends d3b {
    public final byte y3 = 0;
    public final wz0 z3;

    public o25(a35 a35Var, Context context, int i, long j, ewb ewbVar) {
        super(context, i, j, ewbVar, null);
        this.z3 = a35Var;
    }

    @Override
    public final int K() {
        switch (this.y3) {
            case 1:
                return ((d3b) this.z3).K();
            default:
                return super.K();
        }
    }

    @Override
    public final m41 j() {
        switch (this.y3) {
            case 0:
                a35 a35Var = (a35) this.z3;
                return new m41(a35Var.c, a35Var.H0);
            default:
                return super.j();
        }
    }

    public o25(d3b d3bVar, Context context, int i, long j, ewb ewbVar, View view) {
        super(context, i, j, ewbVar, view);
        this.z3 = d3bVar;
    }
}
