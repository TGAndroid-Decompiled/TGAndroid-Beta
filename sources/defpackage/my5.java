package defpackage;

import android.content.Context;
public final class my5 extends rtb {
    public final ny5 E;
    public final ow3 x;
    public boolean y;

    public my5(ny5 ny5Var, Context context) {
        super(context);
        this.E = ny5Var;
        this.x = new ow3(this, (byte) 18);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ow3 ow3Var = this.x;
        am.r(ow3Var);
        if (this.y) {
            am.g3(ow3Var, 500L);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        am.r(this.x);
    }
}
