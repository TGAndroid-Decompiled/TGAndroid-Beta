package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class vp7 extends ub4 {
    public final int F;
    public final mn0 G;

    public vp7(mn0 mn0Var, Context context, cq7 cq7Var, ysb ysbVar, zh7 zh7Var, int i) {
        super(context, cq7Var, ysbVar, zh7Var);
        this.G = mn0Var;
        this.F = i;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!((gq7) this.G.c).y0(this.F) && super.onInterceptTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }
}
