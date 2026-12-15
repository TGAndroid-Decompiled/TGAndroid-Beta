package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class s2d extends ro3 {
    public final t2d M;

    public s2d(t2d t2dVar, Context context) {
        super(context);
        this.M = t2dVar;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.M.y && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }
}
