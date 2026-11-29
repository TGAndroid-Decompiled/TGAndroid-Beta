package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class k22 extends tr4 {
    public final o22 L;

    public k22(o22 o22Var, wqb wqbVar, Context context) {
        super(context, wqbVar);
        this.L = o22Var;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.L.d1(this.r, true);
        return super.onInterceptTouchEvent(motionEvent);
    }
}
