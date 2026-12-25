package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class rp3 extends mz4 {
    public final byte O;

    public rp3(Context context, z6c z6cVar, byte b) {
        super(context, z6cVar);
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
