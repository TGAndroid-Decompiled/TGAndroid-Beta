package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class mu7 extends oe4 {
    public final int I;
    public final ap0 J;

    public mu7(ap0 ap0Var, Context context, su7 su7Var, ule uleVar, yl7 yl7Var, int i) {
        super(context, su7Var, uleVar, yl7Var);
        this.J = ap0Var;
        this.I = i;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!((xu7) this.J.c).b1(this.I) && super.onInterceptTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }
}
