package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class dl3 extends lj3 {
    public final om3 P0;

    public dl3(om3 om3Var, Context context, om3 om3Var2, int i, int i2) {
        super(context, om3Var2, i, i2);
        this.P0 = om3Var;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!om3.q2(this.P0).C() && super.dispatchTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }
}
