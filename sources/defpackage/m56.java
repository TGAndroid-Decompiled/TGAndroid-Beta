package defpackage;

import android.content.Context;
public final class m56 extends b04 {
    public final y56 z1;

    public m56(y56 y56Var, Context context, y46 y46Var) {
        super(y46Var, context, false, false);
        this.z1 = y56Var;
    }

    @Override
    public final boolean A0(Integer num) {
        if (num.intValue() == 6) {
            qd1 qd1Var = this.z1.B1;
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
