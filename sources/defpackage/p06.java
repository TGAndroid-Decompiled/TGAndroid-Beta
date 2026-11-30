package defpackage;

import android.content.Context;
public final class p06 extends lx3 {
    public final b16 D1;

    public p06(b16 b16Var, Context context, c06 c06Var) {
        super(c06Var, context, false, false);
        this.D1 = b16Var;
    }

    @Override
    public final boolean F0(Integer num) {
        if (num.intValue() == 6) {
            ic1 ic1Var = this.D1.P1;
            if (ic1Var != null && ic1Var.c()) {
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
