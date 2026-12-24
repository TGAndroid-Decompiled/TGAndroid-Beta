package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class tp3 extends oz4 {
    public final byte O;

    public tp3(Context context, h8c h8cVar, byte b) {
        super(context, h8cVar);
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
