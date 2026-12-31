package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class v04 extends u04 {
    public final w04 S;

    public v04(w04 w04Var, Context context, int i) {
        super(w04Var.s, context, i);
        this.S = w04Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.S.d(motionEvent);
        return super.onTouchEvent(motionEvent);
    }
}
