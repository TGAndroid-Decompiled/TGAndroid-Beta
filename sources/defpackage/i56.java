package defpackage;

import android.content.Context;
public final class i56 extends v04 {
    public final t56 C1;

    public i56(t56 t56Var, Context context, u46 u46Var) {
        super(u46Var, context, false, false);
        this.C1 = t56Var;
    }

    @Override
    public final boolean A0(Integer num) {
        if (num.intValue() == 6) {
            vd1 vd1Var = this.C1.E1;
            if (vd1Var != null && vd1Var.c()) {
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
