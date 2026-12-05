package defpackage;

import android.content.Context;
import android.view.View;
public final class e15 extends d2b {
    public final byte u3 = 1;
    public final mz0 v3;

    public e15(q15 q15Var, Context context, int i, long j, hvb hvbVar) {
        super(context, i, j, hvbVar, null);
        this.v3 = q15Var;
    }

    @Override
    public final int K() {
        switch (this.u3) {
            case 1:
                return ((d2b) this.v3).K();
            default:
                return super.K();
        }
    }

    @Override
    public final c41 j() {
        switch (this.u3) {
            case 0:
                q15 q15Var = (q15) this.v3;
                return new c41(q15Var.c, q15Var.H0);
            default:
                return super.j();
        }
    }

    public e15(d2b d2bVar, Context context, int i, long j, hvb hvbVar, View view) {
        super(context, i, j, hvbVar, view);
        this.v3 = d2bVar;
    }
}
