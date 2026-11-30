package defpackage;

import android.content.Context;
import android.view.ViewGroup;
public final class ax7 extends r99 {
    public final Context c;
    public final cx7 d;

    public ax7(cx7 cx7Var, Context context) {
        this.d = cx7Var;
        this.c = context;
    }

    @Override
    public final void t(na9 na9Var, int i) {
        float f;
        bx7 bx7Var = (bx7) na9Var.a;
        ViewGroup.LayoutParams layoutParams = bx7Var.getLayoutParams();
        cx7 cx7Var = this.d;
        layoutParams.height = ((cx7Var.getHeight() - cx7Var.getPaddingTop()) - cx7Var.getPaddingBottom()) / 2;
        y88 y88Var = cx7Var.i3;
        if (y88Var != null) {
            bx7Var.a = y88Var.b(i);
            bx7Var.invalidate();
            if (cx7Var.h3 == i) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            bx7Var.b = f;
            bx7Var.invalidate();
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        return new na9(new bx7(this.d, this.c));
    }
}
