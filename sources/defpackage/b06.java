package defpackage;

import android.content.Context;
public final class b06 extends fje {
    public final c06 H;
    public final ru3 x;
    public boolean y;

    public b06(c06 c06Var, Context context) {
        super(context);
        this.H = c06Var;
        this.x = new ru3(this, (byte) 21);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ru3 ru3Var = this.x;
        nm.r(ru3Var);
        if (this.y) {
            nm.i3(ru3Var, 500L);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nm.r(this.x);
    }
}
