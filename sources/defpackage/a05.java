package defpackage;

import android.content.Context;
import android.view.View;
public final class a05 extends xza {
    public final byte u3 = 0;
    public final zy0 v3;

    public a05(m05 m05Var, Context context, int i, long j, atb atbVar) {
        super(context, i, j, atbVar, null);
        this.v3 = m05Var;
    }

    @Override
    public final int K() {
        switch (this.u3) {
            case 1:
                return ((xza) this.v3).K();
            default:
                return super.K();
        }
    }

    @Override
    public final p31 j() {
        switch (this.u3) {
            case 0:
                m05 m05Var = (m05) this.v3;
                return new p31(m05Var.c, m05Var.H0);
            default:
                return super.j();
        }
    }

    public a05(xza xzaVar, Context context, int i, long j, atb atbVar, View view) {
        super(context, i, j, atbVar, view);
        this.v3 = xzaVar;
    }
}
