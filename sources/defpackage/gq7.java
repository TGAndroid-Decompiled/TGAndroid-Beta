package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class gq7 extends nc4 {
    public final int I;
    public final to0 J;

    public gq7(to0 to0Var, Context context, mq7 mq7Var, wue wueVar, uh7 uh7Var, int i) {
        super(context, mq7Var, wueVar, uh7Var);
        this.J = to0Var;
        this.I = i;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!((rq7) this.J.c).b1(this.I) && super.onInterceptTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }
}
