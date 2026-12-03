package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class el3 extends it4 {
    public final byte L;

    public el3(Context context, rtb rtbVar, byte b) {
        super(context, rtbVar);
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
