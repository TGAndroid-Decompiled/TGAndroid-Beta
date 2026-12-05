package defpackage;

import android.content.Context;
public final class fx5 extends tsb {
    public final gx5 E;
    public final hw3 x;
    public boolean y;

    public fx5(gx5 gx5Var, Context context) {
        super(context);
        this.E = gx5Var;
        this.x = new hw3(this, (byte) 18);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        hw3 hw3Var = this.x;
        pl.r(hw3Var);
        if (this.y) {
            pl.f3(hw3Var, 500L);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        pl.r(this.x);
    }
}
