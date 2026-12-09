package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class u0d extends fo3 {
    public final v0d M;

    public u0d(v0d v0dVar, Context context) {
        super(context);
        this.M = v0dVar;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.M.y && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }
}
