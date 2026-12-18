package defpackage;

import android.content.Context;
public final class q46 extends r3c {
    public final r46 H;
    public final rz3 x;
    public boolean y;

    public q46(r46 r46Var, Context context) {
        super(context);
        this.H = r46Var;
        this.x = new rz3(this, (byte) 18);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rz3 rz3Var = this.x;
        cm.r(rz3Var);
        if (this.y) {
            cm.g3(rz3Var, 500L);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cm.r(this.x);
    }
}
