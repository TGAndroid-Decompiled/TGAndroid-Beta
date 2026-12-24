package defpackage;

import android.content.Context;
public final class nb6 extends d44 {
    public final zb6 C1;

    public nb6(zb6 zb6Var, Context context, za6 za6Var) {
        super(za6Var, context, false, false);
        this.C1 = zb6Var;
    }

    @Override
    public final boolean A0(Integer num) {
        if (num.intValue() == 6) {
            kf1 kf1Var = this.C1.E1;
            if (kf1Var != null && kf1Var.c()) {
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
