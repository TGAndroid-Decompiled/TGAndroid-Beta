package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class d04 extends c04 {
    public final e04 P;

    public d04(e04 e04Var, Context context, int i) {
        super(e04Var.s, context, i);
        this.P = e04Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.P.d(motionEvent);
        return super.onTouchEvent(motionEvent);
    }
}
