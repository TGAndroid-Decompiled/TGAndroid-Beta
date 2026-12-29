package defpackage;

import android.content.Context;
import android.view.View;
public final class k45 extends v4b {
    public final byte F3 = 1;
    public final d01 G3;

    public k45(x45 x45Var, Context context, int i, long j, ule uleVar) {
        super(context, i, j, uleVar, null);
        this.G3 = x45Var;
    }

    @Override
    public final int J() {
        switch (this.F3) {
            case 1:
                return ((v4b) this.G3).J();
            default:
                return super.J();
        }
    }

    @Override
    public final v41 i() {
        switch (this.F3) {
            case 0:
                x45 x45Var = (x45) this.G3;
                return new v41(x45Var.c, x45Var.K0);
            default:
                return super.i();
        }
    }

    public k45(v4b v4bVar, Context context, int i, long j, ule uleVar, View view) {
        super(context, i, j, uleVar, view);
        this.G3 = v4bVar;
    }
}
