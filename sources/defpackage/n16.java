package defpackage;

import android.content.Context;
public final class n16 extends jy3 {
    public final z16 z1;

    public n16(z16 z16Var, Context context, a16 a16Var) {
        super(a16Var, context, false, false);
        this.z1 = z16Var;
    }

    @Override
    public final boolean z0(Integer num) {
        if (num.intValue() == 6) {
            tc1 tc1Var = this.z1.P1;
            if (tc1Var != null && tc1Var.c()) {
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
