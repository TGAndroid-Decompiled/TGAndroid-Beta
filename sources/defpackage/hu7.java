package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class hu7 extends td4 {
    public final int F;
    public final io0 G;

    public hu7(io0 io0Var, Context context, nu7 nu7Var, k0c k0cVar, cm7 cm7Var, int i) {
        super(context, nu7Var, k0cVar, cm7Var);
        this.G = io0Var;
        this.F = i;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!((su7) this.G.c).U0(this.F) && super.onInterceptTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }
}
