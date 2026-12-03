package defpackage;

import android.content.Context;
public final class g26 extends cz3 {
    public final s26 z1;

    public g26(s26 s26Var, Context context, t16 t16Var) {
        super(t16Var, context, false, false);
        this.z1 = s26Var;
    }

    @Override
    public final boolean z0(Integer num) {
        if (num.intValue() == 6) {
            fd1 fd1Var = this.z1.T1;
            if (fd1Var != null && fd1Var.c()) {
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
