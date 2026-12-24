package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class r08 extends ni4 {
    public final int I;
    public final aq0 J;

    public r08(aq0 aq0Var, Context context, x08 x08Var, h8c h8cVar, ds7 ds7Var, int i) {
        super(context, x08Var, h8cVar, ds7Var);
        this.J = aq0Var;
        this.I = i;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!((c18) this.J.c).b1(this.I) && super.onInterceptTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }
}
