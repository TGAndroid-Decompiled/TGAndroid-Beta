package defpackage;

import android.content.Context;
import android.view.ViewGroup;
public final class c08 extends sc9 {
    public final Context c;
    public final e08 d;

    public c08(e08 e08Var, Context context) {
        this.d = e08Var;
        this.c = context;
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        float f;
        d08 d08Var = (d08) pd9Var.a;
        ViewGroup.LayoutParams layoutParams = d08Var.getLayoutParams();
        e08 e08Var = this.d;
        layoutParams.height = ((e08Var.getHeight() - e08Var.getPaddingTop()) - e08Var.getPaddingBottom()) / 2;
        ac8 ac8Var = e08Var.i3;
        if (ac8Var != null) {
            d08Var.a = ac8Var.b(i);
            d08Var.invalidate();
            if (e08Var.h3 == i) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            d08Var.b = f;
            d08Var.invalidate();
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        return new pd9(new d08(this.d, this.c));
    }
}
