package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class n2d extends ro3 {
    public final o2d M;

    public n2d(o2d o2dVar, Context context) {
        super(context);
        this.M = o2dVar;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.M.y && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }
}
