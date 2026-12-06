package defpackage;

import android.content.Context;
public final class kx5 extends atb {
    public final lx5 E;
    public final lw3 x;
    public boolean y;

    public kx5(lx5 lx5Var, Context context) {
        super(context);
        this.E = lx5Var;
        this.x = new lw3(this, (byte) 18);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lw3 lw3Var = this.x;
        ul.r(lw3Var);
        if (this.y) {
            ul.f3(lw3Var, 500L);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ul.r(this.x);
    }
}
