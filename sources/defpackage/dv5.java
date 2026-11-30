package defpackage;

import android.content.Context;
public final class dv5 extends fpb {
    public final ev5 E;
    public final l04 x;
    public boolean y;

    public dv5(ev5 ev5Var, Context context) {
        super(context);
        this.E = ev5Var;
        this.x = new l04(this, (byte) 16);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        l04 l04Var = this.x;
        hl.r(l04Var);
        if (this.y) {
            hl.e3(l04Var, 500L);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        hl.r(this.x);
    }
}
