package defpackage;

import android.content.Context;
import android.view.View;
public final class l85 extends geb {
    public final byte F3 = 1;
    public final e11 G3;

    public l85(x85 x85Var, Context context, int i, long j, krd krdVar) {
        super(context, i, j, krdVar, null);
        this.G3 = x85Var;
    }

    @Override
    public final int I() {
        switch (this.F3) {
            case 1:
                return ((geb) this.G3).I();
            default:
                return super.I();
        }
    }

    @Override
    public final x51 j() {
        switch (this.F3) {
            case 0:
                x85 x85Var = (x85) this.G3;
                return new x51(x85Var.c, x85Var.K0);
            default:
                return super.j();
        }
    }

    public l85(geb gebVar, Context context, int i, long j, krd krdVar, View view) {
        super(context, i, j, krdVar, view);
        this.G3 = gebVar;
    }
}
