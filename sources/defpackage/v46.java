package defpackage;

import android.content.Context;
public final class v46 extends yz3 {
    public final h56 z1;

    public v46(h56 h56Var, Context context, i46 i46Var) {
        super(i46Var, context, false, false);
        this.z1 = h56Var;
    }

    @Override
    public final boolean z0(Integer num) {
        if (num.intValue() == 6) {
            td1 td1Var = this.z1.A1;
            if (td1Var != null && td1Var.c()) {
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
