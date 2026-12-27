package defpackage;

import android.content.Context;
public final class iu1 extends yx1 {
    public final rx1 Q;

    public iu1(rx1 rx1Var, Context context, krd krdVar, et1 et1Var, go0 go0Var) {
        super(context, krdVar, et1Var, go0Var);
        this.Q = rx1Var;
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        super.setVisibility(i);
        bsh bshVar = this.Q.Sd;
        boolean z2 = false;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        if (getMeasuredWidth() > 0) {
            z2 = true;
        }
        bshVar.s(3, z, z2);
    }
}
