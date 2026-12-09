package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class os7 extends gd4 {
    public final int F;
    public final jo0 G;

    public os7(jo0 jo0Var, Context context, us7 us7Var, iwb iwbVar, xh7 xh7Var, int i) {
        super(context, us7Var, iwbVar, xh7Var);
        this.G = jo0Var;
        this.F = i;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!((zs7) this.G.c).W0(this.F) && super.onInterceptTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }
}
