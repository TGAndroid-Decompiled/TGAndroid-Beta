package defpackage;

import android.content.Context;
public final class b46 extends mz3 {
    public final o46 z1;

    public b46(o46 o46Var, Context context, o36 o36Var) {
        super(o36Var, context, false, false);
        this.z1 = o46Var;
    }

    @Override
    public final boolean z0(Integer num) {
        if (num.intValue() == 6) {
            qd1 qd1Var = this.z1.z1;
            if (qd1Var != null && qd1Var.c()) {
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
