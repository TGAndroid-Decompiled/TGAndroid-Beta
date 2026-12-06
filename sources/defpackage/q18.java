package defpackage;

import android.content.Context;
import android.view.ViewGroup;
public final class q18 extends ie9 {
    public final Context c;
    public final s18 d;

    public q18(s18 s18Var, Context context) {
        this.d = s18Var;
        this.c = context;
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        float f;
        r18 r18Var = (r18) ef9Var.a;
        ViewGroup.LayoutParams layoutParams = r18Var.getLayoutParams();
        s18 s18Var = this.d;
        layoutParams.height = ((s18Var.getHeight() - s18Var.getPaddingTop()) - s18Var.getPaddingBottom()) / 2;
        pd8 pd8Var = s18Var.j3;
        if (pd8Var != null) {
            r18Var.a = pd8Var.b(i);
            r18Var.invalidate();
            if (s18Var.i3 == i) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            r18Var.b = f;
            r18Var.invalidate();
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        return new ef9(new r18(this.d, this.c));
    }
}
