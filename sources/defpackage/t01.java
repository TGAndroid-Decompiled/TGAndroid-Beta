package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class t01 extends w8a {
    public final byte q0;

    public t01(Context context, vne vneVar) {
        super(vneVar, context, false);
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

    public t01(Context context, boolean z, ule uleVar, byte b) {
        super(uleVar, context, z);
        this.q0 = b;
    }

    public t01(Context context) {
        super(context);
        this.q0 = (byte) 1;
    }
}
