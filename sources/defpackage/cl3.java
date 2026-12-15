package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class cl3 extends kj3 {
    public final nm3 P0;

    public cl3(nm3 nm3Var, Context context, nm3 nm3Var2, int i, int i2) {
        super(context, nm3Var2, i, i2);
        this.P0 = nm3Var;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!nm3.q2(this.P0).C() && super.dispatchTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }
}
