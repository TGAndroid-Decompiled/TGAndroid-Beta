package defpackage;

import android.content.Context;
import android.view.ViewGroup;
public final class rb8 extends to9 {
    public final Context c;
    public final tb8 d;

    public rb8(tb8 tb8Var, Context context) {
        this.d = tb8Var;
        this.c = context;
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        float f;
        sb8 sb8Var = (sb8) pp9Var.a;
        ViewGroup.LayoutParams layoutParams = sb8Var.getLayoutParams();
        tb8 tb8Var = this.d;
        layoutParams.height = ((tb8Var.getHeight() - tb8Var.getPaddingTop()) - tb8Var.getPaddingBottom()) / 2;
        rn8 rn8Var = tb8Var.l3;
        if (rn8Var != null) {
            sb8Var.a = rn8Var.b(i);
            sb8Var.invalidate();
            if (tb8Var.k3 == i) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            sb8Var.b = f;
            sb8Var.invalidate();
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        return new pp9(new sb8(this.d, this.c));
    }
}
