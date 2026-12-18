package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class ez7 extends jh4 {
    public final int I;
    public final ap0 J;

    public ez7(ap0 ap0Var, Context context, kz7 kz7Var, f6c f6cVar, do7 do7Var, int i) {
        super(context, kz7Var, f6cVar, do7Var);
        this.J = ap0Var;
        this.I = i;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!((pz7) this.J.c).e1(this.I) && super.onInterceptTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }
}
