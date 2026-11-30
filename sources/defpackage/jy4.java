package defpackage;

import android.content.Context;
import android.view.View;
public final class jy4 extends kxa {
    public final byte y3 = 1;
    public final oy0 z3;

    public jy4(vy4 vy4Var, Context context, int i, long j, kqb kqbVar) {
        super(context, i, j, kqbVar, null);
        this.z3 = vy4Var;
    }

    @Override
    public final int O() {
        switch (this.y3) {
            case 1:
                return ((kxa) this.z3).O();
            default:
                return super.O();
        }
    }

    @Override
    public final e31 j() {
        switch (this.y3) {
            case 0:
                vy4 vy4Var = (vy4) this.z3;
                return new e31(vy4Var.c, vy4Var.J0);
            default:
                return super.j();
        }
    }

    public jy4(kxa kxaVar, Context context, int i, long j, kqb kqbVar, View view) {
        super(context, i, j, kqbVar, view);
        this.z3 = kxaVar;
    }
}
