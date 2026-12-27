package defpackage;

import android.content.Context;
public final class r56 extends xod {
    public final s56 H;
    public final u04 x;
    public boolean y;

    public r56(s56 s56Var, Context context) {
        super(context);
        this.H = s56Var;
        this.x = new u04(this, (byte) 18);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        u04 u04Var = this.x;
        an.r(u04Var);
        if (this.y) {
            an.i3(u04Var, 500L);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        an.r(this.x);
    }
}
