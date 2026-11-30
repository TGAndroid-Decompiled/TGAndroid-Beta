package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class ez3 extends dz3 {
    public final fz3 P;

    public ez3(fz3 fz3Var, Context context, int i) {
        super(fz3Var.s, context, i);
        this.P = fz3Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.P.d(motionEvent);
        return super.onTouchEvent(motionEvent);
    }
}
