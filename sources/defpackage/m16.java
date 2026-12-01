package defpackage;

import android.content.Context;
public final class m16 extends iy3 {
    public final y16 z1;

    public m16(y16 y16Var, Context context, z06 z06Var) {
        super(z06Var, context, false, false);
        this.z1 = y16Var;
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
