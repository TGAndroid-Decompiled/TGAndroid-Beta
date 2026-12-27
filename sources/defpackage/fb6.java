package defpackage;

import android.content.Context;
public final class fb6 extends y34 {
    public final rb6 C1;

    public fb6(rb6 rb6Var, Context context, ra6 ra6Var) {
        super(ra6Var, context, false, false);
        this.C1 = rb6Var;
    }

    @Override
    public final boolean A0(Integer num) {
        if (num.intValue() == 6) {
            ef1 ef1Var = this.C1.E1;
            if (ef1Var != null && ef1Var.c()) {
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
