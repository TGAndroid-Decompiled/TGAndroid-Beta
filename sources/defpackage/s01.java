package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class s01 extends a7a {
    public final byte q0;

    public s01(Context context, wke wkeVar) {
        super(wkeVar, context, false);
        this.q0 = (byte) 3;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.q0) {
            case 0:
                if (motionEvent.getAction() == 0) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                return d(motionEvent);
            case 1:
                if (motionEvent.getAction() == 0) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                return d(motionEvent);
            case 2:
                if (motionEvent.getAction() == 0) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                return d(motionEvent);
            default:
                if (motionEvent.getAction() == 0) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                return d(motionEvent);
        }
    }

    public s01(Context context, boolean z, wie wieVar, byte b) {
        super(wieVar, context, z);
        this.q0 = b;
    }

    public s01(Context context) {
        super(context);
        this.q0 = (byte) 1;
    }
}
