package defpackage;

import android.content.Context;
public final class vu5 extends job {
    public final wu5 E;
    public final e14 x;
    public boolean y;

    public vu5(wu5 wu5Var, Context context) {
        super(context);
        this.E = wu5Var;
        this.x = new e14(this, (byte) 16);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        e14 e14Var = this.x;
        hm.r(e14Var);
        if (this.y) {
            hm.d3(e14Var, 500L);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        hm.r(this.x);
    }
}
