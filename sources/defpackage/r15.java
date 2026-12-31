package defpackage;

import android.content.Context;
import android.view.View;
public final class r15 extends zxa {
    public final byte F3 = 0;
    public final sz0 G3;

    public r15(d25 d25Var, Context context, int i, long j, wue wueVar) {
        super(context, i, j, wueVar, null);
        this.G3 = d25Var;
    }

    @Override
    public final int I() {
        switch (this.F3) {
            case 1:
                return ((zxa) this.G3).I();
            default:
                return super.I();
        }
    }

    @Override
    public final j41 j() {
        switch (this.F3) {
            case 0:
                d25 d25Var = (d25) this.G3;
                return new j41(d25Var.c, d25Var.K0);
            default:
                return super.j();
        }
    }

    public r15(zxa zxaVar, Context context, int i, long j, wue wueVar, View view) {
        super(context, i, j, wueVar, view);
        this.G3 = zxaVar;
    }
}
