package defpackage;

import android.content.Context;
public final class ea6 extends v24 {
    public final ra6 C1;

    public ea6(ra6 ra6Var, Context context, r96 r96Var) {
        super(r96Var, context, false, false);
        this.C1 = ra6Var;
    }

    @Override
    public final boolean y0(Integer num) {
        if (num.intValue() == 6) {
            ke1 ke1Var = this.C1.D1;
            if (ke1Var != null && ke1Var.c()) {
                return true;
            }
            return false;
        } else if (num.intValue() == 2) {
            return true;
        } else {
            return false;
        }
    }
}
