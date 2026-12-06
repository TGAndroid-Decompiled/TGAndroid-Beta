package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class b0d extends co3 {
    public final c0d M;

    public b0d(c0d c0dVar, Context context) {
        super(context);
        this.M = c0dVar;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.M.y && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }
}
