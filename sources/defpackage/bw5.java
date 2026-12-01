package defpackage;

import android.content.Context;
public final class bw5 extends iqb {
    public final cw5 E;
    public final lv3 x;
    public boolean y;

    public bw5(cw5 cw5Var, Context context) {
        super(context);
        this.E = cw5Var;
        this.x = new lv3(this, (byte) 18);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lv3 lv3Var = this.x;
        gl.r(lv3Var);
        if (this.y) {
            gl.e3(lv3Var, 500L);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gl.r(this.x);
    }
}
