package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class o12 extends tr4 {
    public final s12 L;

    public o12(s12 s12Var, trb trbVar, Context context) {
        super(context, trbVar);
        this.L = s12Var;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.L.d1(this.r, true);
        return super.onInterceptTouchEvent(motionEvent);
    }
}
