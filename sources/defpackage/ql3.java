package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class ql3 extends zj3 {
    public final zm3 S0;

    public ql3(zm3 zm3Var, Context context, zm3 zm3Var2, int i, int i2) {
        super(context, zm3Var2, i, i2);
        this.S0 = zm3Var;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!zm3.x2(this.S0).D() && super.dispatchTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }
}
