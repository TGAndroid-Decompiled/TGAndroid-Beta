package defpackage;

import android.content.Context;
public final class nz5 extends qvb {
    public final oz5 E;
    public final ex3 x;
    public boolean y;

    public nz5(oz5 oz5Var, Context context) {
        super(context);
        this.E = oz5Var;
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
