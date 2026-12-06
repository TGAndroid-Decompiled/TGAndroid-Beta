package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class fr7 extends cd4 {
    public final int F;
    public final eo0 G;

    public fr7(eo0 eo0Var, Context context, mr7 mr7Var, nvb nvbVar, ej7 ej7Var, int i) {
        super(context, mr7Var, nvbVar, ej7Var);
        this.G = eo0Var;
        this.F = i;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!((rr7) this.G.c).T0(this.F) && super.onInterceptTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }
}
