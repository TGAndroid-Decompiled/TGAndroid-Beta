package defpackage;

import android.content.Context;
public final class st1 extends gx1 {
    public final zw1 Q;

    public st1(zw1 zw1Var, Context context, f6c f6cVar, ms1 ms1Var, jn0 jn0Var) {
        super(context, f6cVar, ms1Var, jn0Var);
        this.Q = zw1Var;
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        super.setVisibility(i);
        i6g i6gVar = this.Q.Nd;
        boolean z2 = false;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        if (getMeasuredWidth() > 0) {
            z2 = true;
        }
        i6gVar.s(3, z, z2);
    }
}
