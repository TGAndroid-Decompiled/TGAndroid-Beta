package defpackage;

import android.content.Context;
public final class m26 extends gg9 {
    public final q26 g3;

    public m26(q26 q26Var, Context context) {
        super(context, null);
        this.g3 = q26Var;
    }

    @Override
    public final void requestLayout() {
        if (this.g3.p1) {
            return;
        }
        super.requestLayout();
    }
}
