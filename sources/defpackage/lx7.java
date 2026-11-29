package defpackage;

import android.content.Context;
import android.view.ViewGroup;
public final class lx7 extends aa9 {
    public final Context c;
    public final nx7 d;

    public lx7(nx7 nx7Var, Context context) {
        this.d = nx7Var;
        this.c = context;
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        float f;
        mx7 mx7Var = (mx7) xa9Var.a;
        ViewGroup.LayoutParams layoutParams = mx7Var.getLayoutParams();
        nx7 nx7Var = this.d;
        layoutParams.height = ((nx7Var.getHeight() - nx7Var.getPaddingTop()) - nx7Var.getPaddingBottom()) / 2;
        j98 j98Var = nx7Var.i3;
        if (j98Var != null) {
            mx7Var.a = j98Var.b(i);
            mx7Var.invalidate();
            if (nx7Var.h3 == i) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            mx7Var.b = f;
            mx7Var.invalidate();
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        return new xa9(new mx7(this.d, this.c));
    }
}
