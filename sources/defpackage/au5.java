package defpackage;

import android.content.Context;
public final class au5 extends xnb {
    public final bu5 E;
    public final i04 x;
    public boolean y;

    public au5(bu5 bu5Var, Context context) {
        super(context);
        this.E = bu5Var;
        this.x = new i04(this, (byte) 16);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        i04 i04Var = this.x;
        gl.r(i04Var);
        if (this.y) {
            gl.e3(i04Var, 500L);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gl.r(this.x);
    }
}
