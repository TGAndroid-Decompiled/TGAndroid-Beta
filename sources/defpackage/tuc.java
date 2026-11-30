package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class tuc extends jm3 {
    public final uuc M;

    public tuc(uuc uucVar, Context context) {
        super(context);
        this.M = uucVar;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.M.y && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }
}
