package defpackage;

import android.content.Context;
import android.view.ViewGroup;
public final class b08 extends rc9 {
    public final Context c;
    public final d08 d;

    public b08(d08 d08Var, Context context) {
        this.d = d08Var;
        this.c = context;
    }

    @Override
    public final void t(od9 od9Var, int i) {
        float f;
        c08 c08Var = (c08) od9Var.a;
        ViewGroup.LayoutParams layoutParams = c08Var.getLayoutParams();
        d08 d08Var = this.d;
        layoutParams.height = ((d08Var.getHeight() - d08Var.getPaddingTop()) - d08Var.getPaddingBottom()) / 2;
        zb8 zb8Var = d08Var.i3;
        if (zb8Var != null) {
            c08Var.a = zb8Var.b(i);
            c08Var.invalidate();
            if (d08Var.h3 == i) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            c08Var.b = f;
            c08Var.invalidate();
        }
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        return new od9(new c08(this.d, this.c));
    }
}
