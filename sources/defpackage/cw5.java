package defpackage;

import android.content.Context;
public final class cw5 extends lqb {
    public final dw5 E;
    public final mv3 x;
    public boolean y;

    public cw5(dw5 dw5Var, Context context) {
        super(context);
        this.E = dw5Var;
        this.x = new mv3(this, (byte) 18);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        mv3 mv3Var = this.x;
        gl.r(mv3Var);
        if (this.y) {
            gl.e3(mv3Var, 500L);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gl.r(this.x);
    }
}
