package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class uzc extends wn3 {
    public final vzc M;

    public uzc(vzc vzcVar, Context context) {
        super(context);
        this.M = vzcVar;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.M.y && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }
}
