package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class ht7 extends ne4 {
    public final int I;
    public final ap0 J;

    public ht7(ap0 ap0Var, Context context, nt7 nt7Var, wie wieVar, sk7 sk7Var, int i) {
        super(context, nt7Var, wieVar, sk7Var);
        this.J = ap0Var;
        this.I = i;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!((st7) this.J.c).b1(this.I) && super.onInterceptTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }
}
