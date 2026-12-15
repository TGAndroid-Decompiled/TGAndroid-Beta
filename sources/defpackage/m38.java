package defpackage;

import android.content.Context;
import android.view.ViewGroup;
public final class m38 extends fg9 {
    public final Context c;
    public final o38 d;

    public m38(o38 o38Var, Context context) {
        this.d = o38Var;
        this.c = context;
    }

    @Override
    public final void t(bh9 bh9Var, int i) {
        float f;
        n38 n38Var = (n38) bh9Var.a;
        ViewGroup.LayoutParams layoutParams = n38Var.getLayoutParams();
        o38 o38Var = this.d;
        layoutParams.height = ((o38Var.getHeight() - o38Var.getPaddingTop()) - o38Var.getPaddingBottom()) / 2;
        nf8 nf8Var = o38Var.j3;
        if (nf8Var != null) {
            n38Var.a = nf8Var.b(i);
            n38Var.invalidate();
            if (o38Var.i3 == i) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            n38Var.b = f;
            n38Var.invalidate();
        }
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        return new bh9(new n38(this.d, this.c));
    }
}
