package defpackage;

import android.content.Context;
import android.view.View;
public final class b35 extends p4b {
    public final wz0 A3;
    public final byte z3 = 0;

    public b35(n35 n35Var, Context context, int i, long j, rxb rxbVar) {
        super(context, i, j, rxbVar, null);
        this.A3 = n35Var;
    }

    @Override
    public final int K() {
        switch (this.z3) {
            case 1:
                return ((p4b) this.A3).K();
            default:
                return super.K();
        }
    }

    @Override
    public final m41 j() {
        switch (this.z3) {
            case 0:
                n35 n35Var = (n35) this.A3;
                return new m41(n35Var.c, n35Var.H0);
            default:
                return super.j();
        }
    }

    public b35(p4b p4bVar, Context context, int i, long j, rxb rxbVar, View view) {
        super(context, i, j, rxbVar, view);
        this.A3 = p4bVar;
    }
}
