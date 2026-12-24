package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class v14 extends u14 {
    public final w14 P;

    public v14(w14 w14Var, Context context, int i) {
        super(w14Var.s, context, i);
        this.P = w14Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.P.d(motionEvent);
        return super.onTouchEvent(motionEvent);
    }
}
