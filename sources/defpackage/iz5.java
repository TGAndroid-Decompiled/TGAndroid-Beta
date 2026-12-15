package defpackage;

import android.content.Context;
public final class iz5 extends fvb {
    public final jz5 E;
    public final bx3 x;
    public boolean y;

    public iz5(jz5 jz5Var, Context context) {
        super(context);
        this.E = jz5Var;
        this.x = new bx3(this, (byte) 18);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        bx3 bx3Var = this.x;
        bm.r(bx3Var);
        if (this.y) {
            bm.g3(bx3Var, 500L);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        bm.r(this.x);
    }
}
