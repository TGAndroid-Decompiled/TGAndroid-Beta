package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class gk3 extends ni3 {
    public final rl3 P0;

    public gk3(rl3 rl3Var, Context context, rl3 rl3Var2, int i, int i2) {
        super(context, rl3Var2, i, i2);
        this.P0 = rl3Var;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!rl3.s2(this.P0).C() && super.dispatchTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }
}
