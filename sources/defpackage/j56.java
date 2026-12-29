package defpackage;

import android.content.Context;
public final class j56 extends w04 {
    public final u56 C1;

    public j56(u56 u56Var, Context context, v46 v46Var) {
        super(v46Var, context, false, false);
        this.C1 = u56Var;
    }

    @Override
    public final boolean A0(Integer num) {
        if (num.intValue() == 6) {
            wd1 wd1Var = this.C1.E1;
            if (wd1Var != null && wd1Var.c()) {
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
