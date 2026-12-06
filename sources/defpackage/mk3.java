package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class mk3 extends ti3 {
    public final xl3 P0;

    public mk3(xl3 xl3Var, Context context, xl3 xl3Var2, int i, int i2) {
        super(context, xl3Var2, i, i2);
        this.P0 = xl3Var;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!xl3.p2(this.P0).C() && super.dispatchTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }
}
