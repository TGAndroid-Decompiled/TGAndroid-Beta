package defpackage;

import android.content.Context;
public final class j06 extends ce9 {
    public final n06 g3;

    public j06(n06 n06Var, Context context) {
        super(context, null);
        this.g3 = n06Var;
    }

    @Override
    public final void requestLayout() {
        if (this.g3.p1) {
            return;
        }
        super.requestLayout();
    }
}
