package defpackage;

import android.content.Context;
import android.view.ViewGroup;
public final class q38 extends ig9 {
    public final Context c;
    public final s38 d;

    public q38(s38 s38Var, Context context) {
        this.d = s38Var;
        this.c = context;
    }

    @Override
    public final void t(eh9 eh9Var, int i) {
        float f;
        r38 r38Var = (r38) eh9Var.a;
        ViewGroup.LayoutParams layoutParams = r38Var.getLayoutParams();
        s38 s38Var = this.d;
        layoutParams.height = ((s38Var.getHeight() - s38Var.getPaddingTop()) - s38Var.getPaddingBottom()) / 2;
        qf8 qf8Var = s38Var.j3;
        if (qf8Var != null) {
            r38Var.a = qf8Var.b(i);
            r38Var.invalidate();
            if (s38Var.i3 == i) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            r38Var.b = f;
            r38Var.invalidate();
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        return new eh9(new r38(this.d, this.c));
    }
}
