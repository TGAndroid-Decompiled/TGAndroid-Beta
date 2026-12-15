package defpackage;

import android.content.Context;
public final class a56 extends b04 {
    public final m56 z1;

    public a56(m56 m56Var, Context context, n46 n46Var) {
        super(n46Var, context, false, false);
        this.z1 = m56Var;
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
