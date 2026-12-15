package defpackage;

import android.content.Context;
import android.view.ViewGroup;
public final class t38 extends lg9 {
    public final Context c;
    public final v38 d;

    public t38(v38 v38Var, Context context) {
        this.d = v38Var;
        this.c = context;
    }

    @Override
    public final void t(hh9 hh9Var, int i) {
        float f;
        u38 u38Var = (u38) hh9Var.a;
        ViewGroup.LayoutParams layoutParams = u38Var.getLayoutParams();
        v38 v38Var = this.d;
        layoutParams.height = ((v38Var.getHeight() - v38Var.getPaddingTop()) - v38Var.getPaddingBottom()) / 2;
        tf8 tf8Var = v38Var.j3;
        if (tf8Var != null) {
            u38Var.a = tf8Var.b(i);
            u38Var.invalidate();
            if (v38Var.i3 == i) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            u38Var.b = f;
            u38Var.invalidate();
        }
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        return new hh9(new u38(this.d, this.c));
    }
}
