package defpackage;

import android.content.Context;
public final class pw5 extends hse {
    public final qw5 H;
    public final bt3 x;
    public boolean y;

    public pw5(qw5 qw5Var, Context context) {
        super(context);
        this.H = qw5Var;
        this.x = new bt3(this, (byte) 21);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        bt3 bt3Var = this.x;
        pm.r(bt3Var);
        if (this.y) {
            pm.i3(bt3Var, 500L);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        pm.r(this.x);
    }
}
