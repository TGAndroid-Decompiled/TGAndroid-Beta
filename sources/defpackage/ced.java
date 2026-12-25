package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class ced extends is3 {
    public final ded P;

    public ced(ded dedVar, Context context) {
        super(context);
        this.P = dedVar;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.P.y && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }
}
