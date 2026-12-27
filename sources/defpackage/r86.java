package defpackage;

import android.content.Context;
public final class r86 extends oo9 {
    public final v86 i3;

    public r86(v86 v86Var, Context context) {
        super(context, null);
        this.i3 = v86Var;
    }

    @Override
    public final void requestLayout() {
        if (this.i3.s1) {
            return;
        }
        super.requestLayout();
    }
}
