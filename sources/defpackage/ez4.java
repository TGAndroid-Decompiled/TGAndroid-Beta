package defpackage;

import android.content.Context;
import android.view.View;
public final class ez4 extends sya {
    public final byte y3 = 0;
    public final oy0 z3;

    public ez4(qz4 qz4Var, Context context, int i, long j, trb trbVar) {
        super(context, i, j, trbVar, null);
        this.z3 = qz4Var;
    }

    @Override
    public final int O() {
        switch (this.y3) {
            case 1:
                return ((sya) this.z3).O();
            default:
                return super.O();
        }
    }

    @Override
    public final e31 j() {
        switch (this.y3) {
            case 0:
                qz4 qz4Var = (qz4) this.z3;
                return new e31(qz4Var.c, qz4Var.J0);
            default:
                return super.j();
        }
    }

    public ez4(sya syaVar, Context context, int i, long j, trb trbVar, View view) {
        super(context, i, j, trbVar, view);
        this.z3 = syaVar;
    }
}
