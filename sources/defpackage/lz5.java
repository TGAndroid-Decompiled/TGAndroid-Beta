package defpackage;

import android.content.Context;
public final class lz5 extends ovb {
    public final mz5 E;
    public final ex3 x;
    public boolean y;

    public lz5(mz5 mz5Var, Context context) {
        super(context);
        this.E = mz5Var;
        this.x = new ex3(this, (byte) 18);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ex3 ex3Var = this.x;
        bm.r(ex3Var);
        if (this.y) {
            bm.g3(ex3Var, 500L);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        bm.r(this.x);
    }
}
