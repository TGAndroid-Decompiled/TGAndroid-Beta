package defpackage;

import android.content.Context;
public final class r26 extends ez3 {
    public final d36 z1;

    public r26(d36 d36Var, Context context, e26 e26Var) {
        super(e26Var, context, false, false);
        this.z1 = d36Var;
    }

    @Override
    public final boolean z0(Integer num) {
        if (num.intValue() == 6) {
            gd1 gd1Var = this.z1.T1;
            if (gd1Var != null && gd1Var.c()) {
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
