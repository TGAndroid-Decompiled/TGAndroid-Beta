package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class de8 extends c14 {
    public final byte l2;

    public de8(Context context, byte b) {
        super(context);
        this.l2 = b;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.l2;
        return false;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.l2) {
            case 0:
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }
}
