package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class p2d extends ro3 {
    public final q2d M;

    public p2d(q2d q2dVar, Context context) {
        super(context);
        this.M = q2dVar;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.M.y && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }
}
