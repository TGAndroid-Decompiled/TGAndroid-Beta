package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class g14 extends f14 {
    public final h14 P;

    public g14(h14 h14Var, Context context, int i) {
        super(h14Var.s, context, i);
        this.P = h14Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.P.d(motionEvent);
        return super.onTouchEvent(motionEvent);
    }
}
