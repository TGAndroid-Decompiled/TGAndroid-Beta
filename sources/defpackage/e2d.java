package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class e2d extends ro3 {
    public final f2d M;

    public e2d(f2d f2dVar, Context context) {
        super(context);
        this.M = f2dVar;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.M.y && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }
}
