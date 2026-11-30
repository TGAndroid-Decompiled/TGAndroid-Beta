package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class hz3 extends gz3 {
    public final iz3 P;

    public hz3(iz3 iz3Var, Context context, int i) {
        super(iz3Var.s, context, i);
        this.P = iz3Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.P.d(motionEvent);
        return super.onTouchEvent(motionEvent);
    }
}
