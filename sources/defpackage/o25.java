package defpackage;

import android.content.Context;
import android.view.View;
public final class o25 extends h3b {
    public final byte v3 = 0;
    public final wz0 w3;

    public o25(a35 a35Var, Context context, int i, long j, iwb iwbVar) {
        super(context, i, j, iwbVar, null);
        this.w3 = a35Var;
    }

    @Override
    public final int K() {
        switch (this.v3) {
            case 1:
                return ((h3b) this.w3).K();
            default:
                return super.K();
        }
    }

    @Override
    public final m41 j() {
        switch (this.v3) {
            case 0:
                a35 a35Var = (a35) this.w3;
                return new m41(a35Var.c, a35Var.H0);
            default:
                return super.j();
        }
    }

    public o25(h3b h3bVar, Context context, int i, long j, iwb iwbVar, View view) {
        super(context, i, j, iwbVar, view);
        this.w3 = h3bVar;
    }
}
