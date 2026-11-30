package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class dwc extends lm3 {
    public final ewc M;

    public dwc(ewc ewcVar, Context context) {
        super(context);
        this.M = ewcVar;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.M.y && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }
}
