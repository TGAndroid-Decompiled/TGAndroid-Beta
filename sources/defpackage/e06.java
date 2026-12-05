package defpackage;

import android.content.Context;
public final class e06 extends td9 {
    public final i06 f3;

    public e06(i06 i06Var, Context context) {
        super(context, null);
        this.f3 = i06Var;
    }

    @Override
    public final void requestLayout() {
        if (this.f3.p1) {
            return;
        }
        super.requestLayout();
    }
}
