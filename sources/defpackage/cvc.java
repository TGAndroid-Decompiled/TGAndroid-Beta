package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class cvc extends gn3 {
    public final evc M;

    public cvc(evc evcVar, Context context) {
        super(context);
        this.M = evcVar;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.M.y && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }
}
