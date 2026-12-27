package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class oo3 extends xm3 {
    public final zp3 S0;

    public oo3(zp3 zp3Var, Context context, zp3 zp3Var2, int i, int i2) {
        super(context, zp3Var2, i, i2);
        this.S0 = zp3Var;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!zp3.x2(this.S0).D() && super.dispatchTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }
}
