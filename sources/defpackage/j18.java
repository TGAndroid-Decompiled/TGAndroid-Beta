package defpackage;

import android.content.Context;
import android.view.ViewGroup;
public final class j18 extends yd9 {
    public final Context c;
    public final l18 d;

    public j18(l18 l18Var, Context context) {
        this.d = l18Var;
        this.c = context;
    }

    @Override
    public final void t(ue9 ue9Var, int i) {
        float f;
        k18 k18Var = (k18) ue9Var.a;
        ViewGroup.LayoutParams layoutParams = k18Var.getLayoutParams();
        l18 l18Var = this.d;
        layoutParams.height = ((l18Var.getHeight() - l18Var.getPaddingTop()) - l18Var.getPaddingBottom()) / 2;
        id8 id8Var = l18Var.i3;
        if (id8Var != null) {
            k18Var.a = id8Var.b(i);
            k18Var.invalidate();
            if (l18Var.h3 == i) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            k18Var.b = f;
            k18Var.invalidate();
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        return new ue9(new k18(this.d, this.c));
    }
}
