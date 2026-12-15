package defpackage;

import android.content.Context;
import android.view.ViewGroup;
public final class r38 extends jg9 {
    public final Context c;
    public final t38 d;

    public r38(t38 t38Var, Context context) {
        this.d = t38Var;
        this.c = context;
    }

    @Override
    public final void t(fh9 fh9Var, int i) {
        float f;
        s38 s38Var = (s38) fh9Var.a;
        ViewGroup.LayoutParams layoutParams = s38Var.getLayoutParams();
        t38 t38Var = this.d;
        layoutParams.height = ((t38Var.getHeight() - t38Var.getPaddingTop()) - t38Var.getPaddingBottom()) / 2;
        rf8 rf8Var = t38Var.j3;
        if (rf8Var != null) {
            s38Var.a = rf8Var.b(i);
            s38Var.invalidate();
            if (t38Var.i3 == i) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            s38Var.b = f;
            s38Var.invalidate();
        }
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        return new fh9(new s38(this.d, this.c));
    }
}
