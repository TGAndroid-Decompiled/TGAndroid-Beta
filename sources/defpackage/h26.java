package defpackage;

import android.content.Context;
public final class h26 extends ag9 {
    public final l26 g3;

    public h26(l26 l26Var, Context context) {
        super(context, null);
        this.g3 = l26Var;
    }

    @Override
    public final void requestLayout() {
        if (this.g3.p1) {
            return;
        }
        super.requestLayout();
    }
}
