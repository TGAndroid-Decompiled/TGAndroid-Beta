package defpackage;

import android.content.Context;
import android.view.View;
public final class b05 extends wza {
    public final byte u3 = 0;
    public final zy0 v3;

    public b05(n05 n05Var, Context context, int i, long j, ysb ysbVar) {
        super(context, i, j, ysbVar, null);
        this.v3 = n05Var;
    }

    @Override
    public final int K() {
        switch (this.u3) {
            case 1:
                return ((wza) this.v3).K();
            default:
                return super.K();
        }
    }

    @Override
    public final p31 j() {
        switch (this.u3) {
            case 0:
                n05 n05Var = (n05) this.v3;
                return new p31(n05Var.c, n05Var.H0);
            default:
                return super.j();
        }
    }

    public b05(wza wzaVar, Context context, int i, long j, ysb ysbVar, View view) {
        super(context, i, j, ysbVar, view);
        this.v3 = wzaVar;
    }
}
