package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class sj3 extends tr4 {
    public final byte L;

    public sj3(Context context, trb trbVar, byte b) {
        super(context, trbVar);
        this.L = b;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.L) {
            case 0:
                if (motionEvent.getAction() == 0 && getAlpha() < 0.25f) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                if (motionEvent.getAction() == 0 && getAlpha() < 0.25f) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
        }
    }
}
