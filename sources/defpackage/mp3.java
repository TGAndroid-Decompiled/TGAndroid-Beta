package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class mp3 extends iz4 {
    public final byte O;

    public mp3(Context context, krd krdVar, byte b) {
        super(context, krdVar);
        this.O = b;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.O) {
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
