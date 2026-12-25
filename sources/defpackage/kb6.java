package defpackage;

import android.content.Context;
public final class kb6 extends b44 {
    public final wb6 C1;

    public kb6(wb6 wb6Var, Context context, wa6 wa6Var) {
        super(wa6Var, context, false, false);
        this.C1 = wb6Var;
    }

    @Override
    public final boolean A0(Integer num) {
        if (num.intValue() == 6) {
            if1 if1Var = this.C1.E1;
            if (if1Var != null && if1Var.c()) {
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
