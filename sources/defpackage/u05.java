package defpackage;

import android.content.Context;
import android.view.View;
public final class u05 extends p0b {
    public final byte u3 = 0;
    public final lz0 v3;

    public u05(g15 g15Var, Context context, int i, long j, rtb rtbVar) {
        super(context, i, j, rtbVar, null);
        this.v3 = g15Var;
    }

    @Override
    public final int K() {
        switch (this.u3) {
            case 1:
                return ((p0b) this.v3).K();
            default:
                return super.K();
        }
    }

    @Override
    public final b41 j() {
        switch (this.u3) {
            case 0:
                g15 g15Var = (g15) this.v3;
                return new b41(g15Var.c, g15Var.H0);
            default:
                return super.j();
        }
    }

    public u05(p0b p0bVar, Context context, int i, long j, rtb rtbVar, View view) {
        super(context, i, j, rtbVar, view);
        this.v3 = p0bVar;
    }
}
