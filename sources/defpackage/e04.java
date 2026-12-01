package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class e04 extends d04 {
    public final f04 P;

    public e04(f04 f04Var, Context context, int i) {
        super(f04Var.s, context, i);
        this.P = f04Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.P.d(motionEvent);
        return super.onTouchEvent(motionEvent);
    }
}
