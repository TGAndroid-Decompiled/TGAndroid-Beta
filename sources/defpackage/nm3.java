package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class nm3 extends jv4 {
    public final byte O;

    public nm3(Context context, ule uleVar, byte b) {
        super(context, uleVar);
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
