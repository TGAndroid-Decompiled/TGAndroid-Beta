package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class n08 extends gi4 {
    public final int I;
    public final wp0 J;

    public n08(wp0 wp0Var, Context context, t08 t08Var, krd krdVar, xr7 xr7Var, int i) {
        super(context, t08Var, krdVar, xr7Var);
        this.J = wp0Var;
        this.I = i;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!((y08) this.J.c).b1(this.I) && super.onInterceptTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }
}
