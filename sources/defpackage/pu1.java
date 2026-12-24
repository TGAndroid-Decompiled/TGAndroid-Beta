package defpackage;

import android.content.Context;
public final class pu1 extends fy1 {
    public final yx1 Q;

    public pu1(yx1 yx1Var, Context context, h8c h8cVar, kt1 kt1Var, ko0 ko0Var) {
        super(context, h8cVar, kt1Var, ko0Var);
        this.Q = yx1Var;
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        super.setVisibility(i);
        u8g u8gVar = this.Q.Rd;
        boolean z2 = false;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        if (getMeasuredWidth() > 0) {
            z2 = true;
        }
        u8gVar.s(3, z, z2);
    }
}
