package defpackage;

import android.content.Context;
public final class i26 extends dz3 {
    public final u26 z1;

    public i26(u26 u26Var, Context context, v16 v16Var) {
        super(v16Var, context, false, false);
        this.z1 = u26Var;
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
