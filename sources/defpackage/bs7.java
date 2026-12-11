package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class bs7 extends fd4 {
    public final int F;
    public final ko0 G;

    public bs7(ko0 ko0Var, Context context, hs7 hs7Var, ewb ewbVar, jh7 jh7Var, int i) {
        super(context, hs7Var, ewbVar, jh7Var);
        this.G = ko0Var;
        this.F = i;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!((ms7) this.G.c).X0(this.F) && super.onInterceptTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }
}
