package defpackage;

import android.content.Context;
public final class h26 extends cz3 {
    public final t26 z1;

    public h26(t26 t26Var, Context context, u16 u16Var) {
        super(u16Var, context, false, false);
        this.z1 = t26Var;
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
