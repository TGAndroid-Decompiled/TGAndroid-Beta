package defpackage;

import android.content.Context;
public final class oy5 extends wtb {
    public final py5 E;
    public final qw3 x;
    public boolean y;

    public oy5(py5 py5Var, Context context) {
        super(context);
        this.E = py5Var;
        this.x = new qw3(this, (byte) 18);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        qw3 qw3Var = this.x;
        bm.r(qw3Var);
        if (this.y) {
            bm.g3(qw3Var, 500L);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        bm.r(this.x);
    }
}
