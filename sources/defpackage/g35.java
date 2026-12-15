package defpackage;

import android.content.Context;
import android.view.View;
public final class g35 extends v4b {
    public final wz0 A3;
    public final byte z3 = 0;

    public g35(s35 s35Var, Context context, int i, long j, cyb cybVar) {
        super(context, i, j, cybVar, null);
        this.A3 = s35Var;
    }

    @Override
    public final int K() {
        switch (this.z3) {
            case 1:
                return ((v4b) this.A3).K();
            default:
                return super.K();
        }
    }

    @Override
    public final m41 j() {
        switch (this.z3) {
            case 0:
                s35 s35Var = (s35) this.A3;
                return new m41(s35Var.c, s35Var.H0);
            default:
                return super.j();
        }
    }

    public g35(v4b v4bVar, Context context, int i, long j, cyb cybVar, View view) {
        super(context, i, j, cybVar, view);
        this.A3 = v4bVar;
    }
}
