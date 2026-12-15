package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class t14 extends s14 {
    public final u14 P;

    public t14(u14 u14Var, Context context, int i) {
        super(u14Var.s, context, i);
        this.P = u14Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.P.d(motionEvent);
        return super.onTouchEvent(motionEvent);
    }
}
