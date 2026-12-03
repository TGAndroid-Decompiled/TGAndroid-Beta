package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class lq7 extends nc4 {
    public final int F;
    public final yn0 G;

    public lq7(yn0 yn0Var, Context context, sq7 sq7Var, rtb rtbVar, mi7 mi7Var, int i) {
        super(context, sq7Var, rtbVar, mi7Var);
        this.G = yn0Var;
        this.F = i;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!((wq7) this.G.c).F0(this.F) && super.onInterceptTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }
}
