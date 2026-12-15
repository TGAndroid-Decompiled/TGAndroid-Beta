package defpackage;

import android.content.Context;
public final class kz5 extends mvb {
    public final lz5 E;
    public final dx3 x;
    public boolean y;

    public kz5(lz5 lz5Var, Context context) {
        super(context);
        this.E = lz5Var;
        this.x = new dx3(this, (byte) 18);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        dx3 dx3Var = this.x;
        bm.r(dx3Var);
        if (this.y) {
            bm.g3(dx3Var, 500L);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        bm.r(this.x);
    }
}
