package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class mq7 extends oc4 {
    public final int F;
    public final zn0 G;

    public mq7(zn0 zn0Var, Context context, tq7 tq7Var, stb stbVar, oi7 oi7Var, int i) {
        super(context, tq7Var, stbVar, oi7Var);
        this.G = zn0Var;
        this.F = i;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!((xq7) this.G.c).F0(this.F) && super.onInterceptTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }
}
