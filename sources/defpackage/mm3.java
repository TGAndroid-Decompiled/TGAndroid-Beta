package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class mm3 extends iv4 {
    public final byte O;

    public mm3(Context context, wie wieVar, byte b) {
        super(context, wieVar);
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
