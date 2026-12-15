package defpackage;

import android.content.Context;
public final class j26 extends dg9 {
    public final n26 g3;

    public j26(n26 n26Var, Context context) {
        super(context, null);
        this.g3 = n26Var;
    }

    @Override
    public final void requestLayout() {
        if (this.g3.p1) {
            return;
        }
        super.requestLayout();
    }
}
