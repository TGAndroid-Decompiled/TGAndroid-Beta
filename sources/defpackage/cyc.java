package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class cyc extends wn3 {
    public final eyc M;

    public cyc(eyc eycVar, Context context) {
        super(context);
        this.M = eycVar;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.M.y && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }
}
