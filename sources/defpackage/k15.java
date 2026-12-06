package defpackage;

import android.content.Context;
import android.view.View;
public final class k15 extends m2b {
    public final byte u3 = 1;
    public final rz0 v3;

    public k15(w15 w15Var, Context context, int i, long j, nvb nvbVar) {
        super(context, i, j, nvbVar, null);
        this.v3 = w15Var;
    }

    @Override
    public final int K() {
        switch (this.u3) {
            case 1:
                return ((m2b) this.v3).K();
            default:
                return super.K();
        }
    }

    @Override
    public final h41 j() {
        switch (this.u3) {
            case 0:
                w15 w15Var = (w15) this.v3;
                return new h41(w15Var.c, w15Var.H0);
            default:
                return super.j();
        }
    }

    public k15(m2b m2bVar, Context context, int i, long j, nvb nvbVar, View view) {
        super(context, i, j, nvbVar, view);
        this.v3 = m2bVar;
    }
}
