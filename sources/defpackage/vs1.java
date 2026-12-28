package defpackage;

import android.content.Context;
public final class vs1 extends fw1 {
    public final yv1 Q;

    public vs1(yv1 yv1Var, Context context, wie wieVar, sr1 sr1Var, kn0 kn0Var) {
        super(context, wieVar, sr1Var, kn0Var);
        this.Q = yv1Var;
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        super.setVisibility(i);
        iii iiiVar = this.Q.Sd;
        boolean z2 = false;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        if (getMeasuredWidth() > 0) {
            z2 = true;
        }
        iiiVar.s(3, z, z2);
    }
}
