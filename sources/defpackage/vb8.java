package defpackage;

import android.content.Context;
import android.view.ViewGroup;
public final class vb8 extends zo9 {
    public final Context c;
    public final xb8 d;

    public vb8(xb8 xb8Var, Context context) {
        this.d = xb8Var;
        this.c = context;
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        float f;
        wb8 wb8Var = (wb8) vp9Var.a;
        ViewGroup.LayoutParams layoutParams = wb8Var.getLayoutParams();
        xb8 xb8Var = this.d;
        layoutParams.height = ((xb8Var.getHeight() - xb8Var.getPaddingTop()) - xb8Var.getPaddingBottom()) / 2;
        vn8 vn8Var = xb8Var.l3;
        if (vn8Var != null) {
            wb8Var.a = vn8Var.b(i);
            wb8Var.invalidate();
            if (xb8Var.k3 == i) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            wb8Var.b = f;
            wb8Var.invalidate();
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        return new vp9(new wb8(this.d, this.c));
    }
}
