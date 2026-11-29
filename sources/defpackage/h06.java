package defpackage;

import android.content.Context;
public final class h06 extends fy3 {
    public final t06 D1;

    public h06(t06 t06Var, Context context, uz5 uz5Var) {
        super(uz5Var, context, false, false);
        this.D1 = t06Var;
    }

    @Override
    public final boolean F0(Integer num) {
        if (num.intValue() == 6) {
            id1 id1Var = this.D1.P1;
            if (id1Var != null && id1Var.c()) {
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
