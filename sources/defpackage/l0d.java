package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class l0d extends eo3 {
    public final m0d M;

    public l0d(m0d m0dVar, Context context) {
        super(context);
        this.M = m0dVar;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.M.y && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }
}
