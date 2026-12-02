package defpackage;

import android.content.Context;
public final class uz5 extends mc9 {
    public final yz5 f3;

    public uz5(yz5 yz5Var, Context context) {
        super(context, null);
        this.f3 = yz5Var;
    }

    @Override
    public final void requestLayout() {
        if (this.f3.p1) {
            return;
        }
        super.requestLayout();
    }
}
