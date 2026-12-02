package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class dyc extends wn3 {
    public final fyc M;

    public dyc(fyc fycVar, Context context) {
        super(context);
        this.M = fycVar;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.M.y && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }
}
