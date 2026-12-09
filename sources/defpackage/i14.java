package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class i14 extends h14 {
    public final j14 P;

    public i14(j14 j14Var, Context context, int i) {
        super(j14Var.s, context, i);
        this.P = j14Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.P.d(motionEvent);
        return super.onTouchEvent(motionEvent);
    }
}
