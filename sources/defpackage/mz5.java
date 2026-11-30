package defpackage;

import android.content.Context;
public final class mz5 extends ix3 {
    public final yz5 D1;

    public mz5(yz5 yz5Var, Context context, zy5 zy5Var) {
        super(zy5Var, context, false, false);
        this.D1 = yz5Var;
    }

    @Override
    public final boolean F0(Integer num) {
        if (num.intValue() == 6) {
            ic1 ic1Var = this.D1.J1;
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
