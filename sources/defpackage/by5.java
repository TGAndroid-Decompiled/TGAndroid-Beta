package defpackage;

import android.content.Context;
public final class by5 extends ra9 {
    public final fy5 f3;

    public by5(fy5 fy5Var, Context context) {
        super(context, null);
        this.f3 = fy5Var;
    }

    @Override
    public final void requestLayout() {
        if (this.f3.t1) {
            return;
        }
        super.requestLayout();
    }
}
