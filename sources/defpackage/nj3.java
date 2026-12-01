package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class nj3 extends uh3 {
    public final yk3 P0;

    public nj3(yk3 yk3Var, Context context, yk3 yk3Var2, int i, int i2) {
        super(context, yk3Var2, i, i2);
        this.P0 = yk3Var;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!yk3.s2(this.P0).C() && super.dispatchTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }
}
