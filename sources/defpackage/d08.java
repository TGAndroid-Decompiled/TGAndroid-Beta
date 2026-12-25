package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class d08 extends li4 {
    public final int I;
    public final zp0 J;

    public d08(zp0 zp0Var, Context context, j08 j08Var, z6c z6cVar, pr7 pr7Var, int i) {
        super(context, j08Var, z6cVar, pr7Var);
        this.J = zp0Var;
        this.I = i;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!((o08) this.J.c).b1(this.I) && super.onInterceptTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }
}
