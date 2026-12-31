package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class i01 extends v2a {
    public final byte q0;

    public i01(Context context, wwe wweVar) {
        super(wweVar, context, false);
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

    public i01(Context context, boolean z, wue wueVar, byte b) {
        super(wueVar, context, z);
        this.q0 = b;
    }

    public i01(Context context) {
        super(context);
        this.q0 = (byte) 1;
    }
}
