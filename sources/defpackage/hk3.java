package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class hk3 extends oi3 {
    public final sl3 P0;

    public hk3(sl3 sl3Var, Context context, sl3 sl3Var2, int i, int i2) {
        super(context, sl3Var2, i, i2);
        this.P0 = sl3Var;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!sl3.s2(this.P0).B() && super.dispatchTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }
}
